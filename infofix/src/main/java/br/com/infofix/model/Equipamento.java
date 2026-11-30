package br.com.infofix.model;
import jakarta.persistence.*;
@Entity @Table(name="equipamentos")
public class Equipamento {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="cliente_id",nullable=false) private Cliente cliente;
 @Column(nullable=false,length=80) private String tipo;
 @Column(nullable=false,length=120) private String modelo;
 @Column(length=100) private String serie;
 protected Equipamento() {}
 public Equipamento(Cliente cliente,String tipo,String modelo,String serie){this.cliente=cliente;atualizar(tipo,modelo,serie);}
 public void atualizar(String tipo,String modelo,String serie){this.tipo=tipo;this.modelo=modelo;this.serie=serie;}
 public Long getId(){return id;} public Cliente getCliente(){return cliente;} public String getTipo(){return tipo;} public String getModelo(){return modelo;} public String getSerie(){return serie;}
}
