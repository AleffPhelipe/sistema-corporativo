package br.com.infofix.dto;
import jakarta.validation.constraints.*;
import br.com.infofix.model.StatusOrdem;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
public final class Dtos {
 private Dtos(){}
 public record ClienteEntrada(@NotBlank @Size(max=120) String nome,@NotBlank @Email @Size(max=150) String email,@Size(max=30) String telefone){}
 public record ClienteSaida(Long id,String nome,String email,String telefone){}
 public record EquipamentoEntrada(@NotNull @Positive Long clienteId,@NotBlank @Size(max=80) String tipo,@NotBlank @Size(max=120) String modelo,@Size(max=100) String serie){}
 public record EquipamentoSaida(Long id,Long clienteId,String cliente,String tipo,String modelo,String serie){}
 public record OrdemEntrada(@NotNull @Positive Long equipamentoId,@NotBlank @Size(max=500) String defeito){}
 public record OrdemAtualizacao(@NotNull StatusOrdem status,@Size(max=1000) String diagnostico,@NotNull @DecimalMin("0.00") @Digits(integer=10,fraction=2) BigDecimal valor){}
 public record OrdemSaida(Long id,Long equipamentoId,String cliente,String equipamento,String defeito,String diagnostico,BigDecimal valor,StatusOrdem status,LocalDateTime abertura,LocalDateTime encerramento,String operador){}
 public record Relatorio(long total,long abertas,long andamento,long concluidas,long canceladas,BigDecimal valorConcluidas,List<OrdemSaida> registros){}
 public record Sessao(String login,List<String> perfis){}
}
