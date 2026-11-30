package br.com.infofix;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import br.com.infofix.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class SistemaTest {
 @Autowired MockMvc mvc; @Autowired ObjectMapper mapper; @Autowired UsuarioRepository usuarios; @Autowired PasswordEncoder encoder;
 @Test void acessoAnonimo() throws Exception {mvc.perform(get("/api/clientes")).andExpect(status().isUnauthorized());}
 @Test void loginReal() throws Exception {mvc.perform(formLogin().user("admin").password("SenhaTesteAdmin123!")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/index.html"));assertThat(encoder.matches("SenhaTesteAdmin123!",usuarios.findByLogin("admin").orElseThrow().getSenhaHash())).isTrue();}
 @Test @WithMockUser(roles="FUNCIONARIO") void permissoes() throws Exception {mvc.perform(get("/api/equipamentos")).andExpect(status().isOk());mvc.perform(get("/api/relatorios")).andExpect(status().isForbidden());mvc.perform(patch("/api/ordens/1/cancelar").with(csrf())).andExpect(status().isForbidden());}
 @Test @WithMockUser(roles="ADMIN") void csrfObrigatorio() throws Exception {mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON).content("{}" )).andExpect(status().isForbidden());}
 private long criar(String rota,String json) throws Exception {return mapper.readTree(mvc.perform(post(rota).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(json)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString()).get("id").asLong();}
 @Test @WithMockUser(roles="ADMIN") void fluxoOrdem() throws Exception {
  long c=criar("/api/clientes","{\"nome\":\"Ana\",\"email\":\"ana@example.com\"}");
  long e=criar("/api/equipamentos","{\"clienteId\":"+c+",\"tipo\":\"Notebook\",\"modelo\":\"N15\"}");
  long o=criar("/api/ordens","{\"equipamentoId\":"+e+",\"defeito\":\"Nao liga\"}");
  String andamento="{\"status\":\"EM_ANDAMENTO\",\"diagnostico\":\"Fonte\",\"valor\":150.00}";
  String conclusao=andamento.replace("EM_ANDAMENTO","CONCLUIDA");
  mvc.perform(put("/api/ordens/"+o).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(conclusao)).andExpect(status().isBadRequest());
  mvc.perform(put("/api/ordens/"+o).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(andamento)).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("EM_ANDAMENTO"));
  mvc.perform(put("/api/ordens/"+o).with(csrf()).contentType(MediaType.APPLICATION_JSON).content(conclusao)).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("CONCLUIDA"));
  mvc.perform(patch("/api/ordens/"+o+"/cancelar").with(csrf())).andExpect(status().isConflict());
  long segunda=criar("/api/ordens","{\"equipamentoId\":"+e+",\"defeito\":\"Outro\"}");
  mvc.perform(patch("/api/ordens/"+segunda+"/cancelar").with(csrf())).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("CANCELADA"));
  mvc.perform(get("/api/relatorios")).andExpect(status().isOk()).andExpect(jsonPath("$.valorConcluidas").value(150.0)).andExpect(jsonPath("$.concluidas").value(1)).andExpect(jsonPath("$.canceladas").value(1));
 }
}
