package br.com.fatec.at1_ci_inicial.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NomeController.class)
class NomeControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarMensagemNomeQuandoGetNomeEndpoint() throws Exception {
        mockMvc.perform(get("/api/nome"))
                .andExpect(status().isOk())
                .andExpect(content().string("Yasmin Pires"));
    }

}