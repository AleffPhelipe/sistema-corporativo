package br.com.infofix.controller;
import br.com.infofix.dto.Dtos.*;
import br.com.infofix.model.StatusOrdem;
import br.com.infofix.service.AssistenciaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
@RestController @RequestMapping("/api")
public class AssistenciaController {
 private final AssistenciaService service;
 public AssistenciaController(AssistenciaService service){this.service=service;}
 @GetMapping("/csrf") public CsrfToken csrf(CsrfToken token){return token;}
 @GetMapping("/sessao") public Sessao sessao(Authentication a){return new Sessao(a.getName(),a.getAuthorities().stream().map(x->x.getAuthority()).toList());}
 @GetMapping("/clientes") public List<ClienteSaida> clientes(@RequestParam(defaultValue="") String q){return service.clientes(q);}
 @PostMapping("/clientes") @ResponseStatus(HttpStatus.CREATED) public ClienteSaida criarCliente(@Valid @RequestBody ClienteEntrada e){return service.criarCliente(e);}
 @PutMapping("/clientes/{id}") public ClienteSaida editarCliente(@PathVariable Long id,@Valid @RequestBody ClienteEntrada e){return service.editarCliente(id,e);}
 @GetMapping("/equipamentos") public List<EquipamentoSaida> equipamentos(@RequestParam(defaultValue="") String q){return service.equipamentos(q);}
 @PostMapping("/equipamentos") @ResponseStatus(HttpStatus.CREATED) public EquipamentoSaida criarEquipamento(@Valid @RequestBody EquipamentoEntrada e){return service.criarEquipamento(e);}
 @PutMapping("/equipamentos/{id}") public EquipamentoSaida editarEquipamento(@PathVariable Long id,@Valid @RequestBody EquipamentoEntrada e){return service.editarEquipamento(id,e);}
 @GetMapping("/ordens") public List<OrdemSaida> ordens(@RequestParam(defaultValue="") String q,@RequestParam(required=false) StatusOrdem status,@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate inicio,@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate fim){return service.ordens(q,status,inicio,fim);}
 @PostMapping("/ordens") @ResponseStatus(HttpStatus.CREATED) public OrdemSaida abrir(@Valid @RequestBody OrdemEntrada e,Authentication a){return service.abrir(e,a.getName());}
 @PutMapping("/ordens/{id}") public OrdemSaida atualizar(@PathVariable Long id,@Valid @RequestBody OrdemAtualizacao e){return service.atualizar(id,e);}
 @PatchMapping("/ordens/{id}/cancelar") public OrdemSaida cancelar(@PathVariable Long id){return service.cancelar(id);}
 @GetMapping("/relatorios") public Relatorio relatorio(@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate inicio,@RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate fim){return service.relatorio(inicio,fim);}
}
