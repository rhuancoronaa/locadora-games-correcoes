package com.locadora.controllers;

import com.locadora.repositories.JogoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(JogoController.class)
public class JogoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JogoRepository jogoRepository;

    @Test
    public void deveListarJogosComSucesso() throws Exception {
        mockMvc.perform(get("/api/jogos"))
               .andExpect(status().isOk());
    }

    @Test
    public void deveNegarDelecaoSemToken() throws Exception {
        // Testando a nova segurança: sem token, deve retornar 403 Forbidden
        mockMvc.perform(delete("/api/jogos/1"))
               .andExpect(status().isForbidden());
    }

    @Test
    public void deveDeletarComTokenCorreto() throws Exception {
        // Testando com o token correto
        mockMvc.perform(delete("/api/jogos/1")
               .header("Authorization", "admin"))
               .andExpect(status().isOk());
    }
}