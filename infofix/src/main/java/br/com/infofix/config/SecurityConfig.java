package br.com.infofix.config;
import br.com.infofix.repository.UsuarioRepository;
import org.springframework.context.annotation.*;
import org.springframework.http.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
@Configuration
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    @Bean UserDetailsService userDetailsService(UsuarioRepository repo){return login->repo.findByLogin(login).map(u->User.withUsername(u.getLogin()).password(u.getSenhaHash()).roles(u.getPerfil()).build()).orElseThrow(()->new UsernameNotFoundException("Usuário não encontrado"));}
    @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a->a
            .requestMatchers("/login.html","/login.js","/style.css","/api/csrf","/error").permitAll()
            .requestMatchers("/api/relatorios").hasRole("ADMIN")
            .requestMatchers(HttpMethod.PATCH,"/api/ordens/*/cancelar").hasRole("ADMIN")
            .requestMatchers("/api/**").hasAnyRole("ADMIN","FUNCIONARIO")
            .anyRequest().authenticated())
            .formLogin(f->f.loginPage("/login.html").loginProcessingUrl("/login").defaultSuccessUrl("/index.html",true).failureUrl("/login.html?erro").permitAll())
            .logout(l->l.logoutUrl("/logout").logoutSuccessUrl("/login.html?saiu").invalidateHttpSession(true).deleteCookies("JSESSIONID"))
            .exceptionHandling(e->e.defaultAuthenticationEntryPointFor(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),new AntPathRequestMatcher("/api/**")));
        return http.build();
    }
}
