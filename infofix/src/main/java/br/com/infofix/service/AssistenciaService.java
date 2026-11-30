package br.com.infofix.service;
import br.com.infofix.dto.Dtos.*;
import br.com.infofix.model.*;
import br.com.infofix.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Service @Transactional(readOnly=true)
public class AssistenciaService {
 private final ClienteRepository clientes; private final EquipamentoRepository equipamentos; private final OrdemRepository ordens;
 private static final ZoneId ZONA=ZoneId.of("America/Fortaleza");
 public AssistenciaService(ClienteRepository clientes,EquipamentoRepository equipamentos,OrdemRepository ordens){this.clientes=clientes;this.equipamentos=equipamentos;this.ordens=ordens;}
 private ResponseStatusException erro(HttpStatus s,String m){return new ResponseStatusException(s,m);}
 private Cliente cliente(Long id){return clientes.findById(id).orElseThrow(()->erro(HttpStatus.NOT_FOUND,"Cliente não encontrado."));}
 private Equipamento equipamento(Long id){return equipamentos.findById(id).orElseThrow(()->erro(HttpStatus.NOT_FOUND,"Equipamento não encontrado."));}
 private OrdemServico ordem(Long id){return ordens.buscarParaAtualizar(id).orElseThrow(()->erro(HttpStatus.NOT_FOUND,"Ordem não encontrada."));}
 private ClienteSaida dto(Cliente c){return new ClienteSaida(c.getId(),c.getNome(),c.getEmail(),c.getTelefone());}
 private EquipamentoSaida dto(Equipamento e){return new EquipamentoSaida(e.getId(),e.getCliente().getId(),e.getCliente().getNome(),e.getTipo(),e.getModelo(),e.getSerie());}
 private OrdemSaida dto(OrdemServico o){Equipamento e=o.getEquipamento();return new OrdemSaida(o.getId(),e.getId(),e.getCliente().getNome(),e.getTipo()+" - "+e.getModelo(),o.getDefeito(),o.getDiagnostico(),o.getValor(),o.getStatus(),o.getAbertura(),o.getEncerramento(),o.getOperador());}
 public List<ClienteSaida> clientes(String q){return clientes.findByNomeContainingIgnoreCaseOrEmailContainingIgnoreCaseOrderByNomeAsc(q,q).stream().map(this::dto).toList();}
 @Transactional public ClienteSaida criarCliente(ClienteEntrada e){String email=e.email().trim().toLowerCase(Locale.ROOT);if(clientes.existsByEmailIgnoreCase(email))throw erro(HttpStatus.CONFLICT,"E-mail já cadastrado.");return dto(clientes.saveAndFlush(new Cliente(e.nome().trim(),email,e.telefone())));}
 @Transactional public ClienteSaida editarCliente(Long id,ClienteEntrada e){Cliente c=cliente(id);String email=e.email().trim().toLowerCase(Locale.ROOT);if(clientes.existsByEmailIgnoreCaseAndIdNot(email,id))throw erro(HttpStatus.CONFLICT,"E-mail já cadastrado.");c.atualizar(e.nome().trim(),email,e.telefone());clientes.flush();return dto(c);}
 private boolean contem(String texto,String q){return texto!=null&&texto.toLowerCase(Locale.ROOT).contains(q.toLowerCase(Locale.ROOT));}
 public List<EquipamentoSaida> equipamentos(String q){return equipamentos.findAll().stream().map(this::dto).filter(e->contem(e.cliente(),q)||contem(e.tipo(),q)||contem(e.modelo(),q)||contem(e.serie(),q)).toList();}
 @Transactional public EquipamentoSaida criarEquipamento(EquipamentoEntrada e){return dto(equipamentos.saveAndFlush(new Equipamento(cliente(e.clienteId()),e.tipo().trim(),e.modelo().trim(),e.serie())));}
 @Transactional public EquipamentoSaida editarEquipamento(Long id,EquipamentoEntrada e){Equipamento atual=equipamento(id);if(!atual.getCliente().getId().equals(e.clienteId()))throw erro(HttpStatus.BAD_REQUEST,"O proprietário não pode ser alterado.");atual.atualizar(e.tipo().trim(),e.modelo().trim(),e.serie());return dto(atual);}
 @Transactional public OrdemSaida abrir(OrdemEntrada e,String operador){return dto(ordens.saveAndFlush(new OrdemServico(equipamento(e.equipamentoId()),e.defeito().trim(),operador,LocalDateTime.now(ZONA))));}
 @Transactional public OrdemSaida atualizar(Long id,OrdemAtualizacao e){OrdemServico o=ordem(id);StatusOrdem atual=o.getStatus(),novo=e.status();if(atual==StatusOrdem.CONCLUIDA||atual==StatusOrdem.CANCELADA)throw erro(HttpStatus.CONFLICT,"Ordem encerrada.");if(novo==StatusOrdem.CANCELADA||novo==StatusOrdem.ABERTA&&atual!=StatusOrdem.ABERTA||novo==StatusOrdem.CONCLUIDA&&atual!=StatusOrdem.EM_ANDAMENTO)throw erro(HttpStatus.BAD_REQUEST,"Transição de status inválida.");if(novo==StatusOrdem.CONCLUIDA&&(e.diagnostico()==null||e.diagnostico().isBlank()))throw erro(HttpStatus.BAD_REQUEST,"Informe o diagnóstico para concluir.");o.atualizar(novo,e.diagnostico(),e.valor(),LocalDateTime.now(ZONA));return dto(o);}
 @Transactional public OrdemSaida cancelar(Long id){OrdemServico o=ordem(id);if(o.getStatus()==StatusOrdem.CONCLUIDA||o.getStatus()==StatusOrdem.CANCELADA)throw erro(HttpStatus.CONFLICT,"Ordem encerrada.");o.atualizar(StatusOrdem.CANCELADA,o.getDiagnostico(),o.getValor(),LocalDateTime.now(ZONA));return dto(o);}
 public List<OrdemSaida> ordens(String q,StatusOrdem status,LocalDate inicio,LocalDate fim){if(inicio!=null&&fim!=null&&inicio.isAfter(fim))throw erro(HttpStatus.BAD_REQUEST,"Período inválido.");return ordens.findAllByOrderByAberturaDesc().stream().map(this::dto).filter(o->(status==null||o.status()==status)&&(inicio==null||!o.abertura().toLocalDate().isBefore(inicio))&&(fim==null||!o.abertura().toLocalDate().isAfter(fim))&&(contem(o.cliente(),q)||contem(o.equipamento(),q)||contem(o.defeito(),q)||contem(o.id().toString(),q))).toList();}
 private long contar(List<OrdemSaida> l,StatusOrdem s){return l.stream().filter(o->o.status()==s).count();}
 public Relatorio relatorio(LocalDate inicio,LocalDate fim){List<OrdemSaida> l=ordens("",null,inicio,fim);return new Relatorio(l.size(),contar(l,StatusOrdem.ABERTA),contar(l,StatusOrdem.EM_ANDAMENTO),contar(l,StatusOrdem.CONCLUIDA),contar(l,StatusOrdem.CANCELADA),l.stream().filter(o->o.status()==StatusOrdem.CONCLUIDA).map(OrdemSaida::valor).reduce(BigDecimal.ZERO,BigDecimal::add),l);}
}
