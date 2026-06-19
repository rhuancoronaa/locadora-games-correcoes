package com.locadora.controllers;

import com.locadora.models.Usuario;
import com.locadora.repositories.UsuarioRepository;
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

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveImpedirEscalonamentoDePrivilegio() throws Exception {
        // Simula tentativa de criar um usuário enviando a ROLE "ADMIN"
        String json = "{\"email\":\"hacker@teste.com\", \"senha\":\"123\", \"role\":\"ADMIN\"}";

        mockMvc.perform(post("/api/usuarios")
               .contentType(MediaType.APPLICATION_JSON)
               .content(json))
               .andExpect(status().isOk());

        // Verifica se o sistema forçou a ROLE "USER" e não permitiu o "ADMIN"
        verify(usuarioRepository).save(argThat(u -> u.getRole().equals("USER")));
    }

    @Test
    public void deveNegarLoginComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("user@teste.com");
        usuario.setSenha("segura123");
        when(usuarioRepository.findByEmail("user@teste.com")).thenReturn(Optional.of(usuario));

        mockMvc.perform(post("/api/login?email=user@teste.com&senha=errada"))
               .andExpect(status().isUnauthorized());
    }
}