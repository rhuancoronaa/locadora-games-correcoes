package com.locadora.controllers;

import com.locadora.models.Jogo;
import com.locadora.models.Usuario; // Import necessário
import com.locadora.repositories.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LocacaoController.class)
public class LocacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean private LocacaoRepository locacaoRepository;
    @MockBean private UsuarioRepository usuarioRepository;
    @MockBean private JogoRepository jogoRepository;

    @Test
    public void deveBloquearLocacaoSemEstoque() throws Exception {
        // 1. Configura um usuário falso para passar na validação inicial
        Usuario usuarioFalso = new Usuario();
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuarioFalso));

        // 2. Configura o jogo sem estoque
        Jogo jogoSemEstoque = new Jogo();
        jogoSemEstoque.setId(1L);
        jogoSemEstoque.setQuantidadeEstoque(0); 
        when(jogoRepository.findById(1L)).thenReturn(Optional.of(jogoSemEstoque));

        // 3. Executa a requisição
        String json = "{\"jogo\":{\"id\":1}}";

        mockMvc.perform(post("/api/locacoes?usuarioId=1")
               .contentType(MediaType.APPLICATION_JSON)
               .content(json))
               .andExpect(status().isBadRequest()); // Agora ele vai chegar aqui e dar certo!
    }
}