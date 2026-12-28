package lab.consigando;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

/** Percorre a aplicação inteira, da API ao PostgreSQL. */
@SpringBootTest
@AutoConfigureMockMvc
class StatusApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void devolveAMensagemGravadaNoBanco() throws Exception {
        mvc.perform(get("/api/v1/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem").value("Tudo no ar! Esta mensagem veio do PostgreSQL."));
    }
}
