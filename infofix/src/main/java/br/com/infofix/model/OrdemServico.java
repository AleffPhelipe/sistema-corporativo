package br.com.infofix.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="ordens_servico")
public class OrdemServico {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="equipamento_id",nullable=false) private Equipamento equipamento;
 @Column(nullable=false,length=500) private String defeito;
 @Column(length=1000) private String diagnostico;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal valor;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private StatusOrdem status;
 @Column(nullable=false) private LocalDateTime abertura;
 private LocalDateTime encerramento;
 @Column(nullable=false,length=100) private String operador;
 protected OrdemServico() {}
 public OrdemServico(Equipamento equipamento,String defeito,String operador,LocalDateTime abertura){this.equipamento=equipamento;this.defeito=defeito;this.operador=operador;this.abertura=abertura;this.status=StatusOrdem.ABERTA;this.valor=BigDecimal.ZERO;}
 public void atualizar(StatusOrdem status,String diagnostico,BigDecimal valor,LocalDateTime agora){this.status=status;this.diagnostico=diagnostico;this.valor=valor;if(status==StatusOrdem.CONCLUIDA||status==StatusOrdem.CANCELADA)this.encerramento=agora;}
 public Long getId(){return id;} public Equipamento getEquipamento(){return equipamento;} public String getDefeito(){return defeito;} public String getDiagnostico(){return diagnostico;} public BigDecimal getValor(){return valor;} public StatusOrdem getStatus(){return status;} public LocalDateTime getAbertura(){return abertura;} public LocalDateTime getEncerramento(){return encerramento;} public String getOperador(){return operador;}
}
