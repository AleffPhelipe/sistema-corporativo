package br.com.infofix.config;
import br.com.infofix.model.Usuario;
import br.com.infofix.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
public class UsuariosIniciais implements CommandLineRunner {
    private final UsuarioRepository repo; private final PasswordEncoder encoder;
    @Value("${app.admin-password}") private String admin;
    @Value("${app.employee-password}") private String funcionario;
    public UsuariosIniciais(UsuarioRepository repo,PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
    @Override public void run(String... args){criar("admin",admin,"ADMIN");criar("funcionario",funcionario,"FUNCIONARIO");}
    private void criar(String login,String senha,String perfil){
        if(repo.findByLogin(login).isPresent())return;
        if(senha==null||senha.length()<12||senha.getBytes(java.nio.charset.StandardCharsets.UTF_8).length>72)throw new IllegalStateException("Configure a senha inicial de "+login+" (mínimo 12 caracteres, máximo 72 bytes).");
        repo.save(new Usuario(login,encoder.encode(senha),perfil));
    }
}
