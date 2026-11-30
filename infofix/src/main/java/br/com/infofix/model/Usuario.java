package br.com.infofix.model;
import jakarta.persistence.*;
@Entity @Table(name="usuarios")
public class Usuario {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,length=80) private String login;
    @Column(nullable=false,length=100) private String senhaHash;
    @Column(nullable=false,length=30) private String perfil;
    protected Usuario(){}
    public Usuario(String login,String senhaHash,String perfil){this.login=login;this.senhaHash=senhaHash;this.perfil=perfil;}
    public String getLogin(){return login;} public String getSenhaHash(){return senhaHash;} public String getPerfil(){return perfil;}
}
