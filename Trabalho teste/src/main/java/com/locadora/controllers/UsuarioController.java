package com.locadora.controllers;

import com.locadora.models.Usuario;
import com.locadora.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class UsuarioController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestParam String email, @RequestParam String senha) {
        return usuarioRepository.findByEmailAndSenha(email, senha)
            .map(u -> ResponseEntity.ok((Object) Collections.singletonMap("message", "Login realizado com sucesso!")))
            .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body((Object) "E-mail ou senha incorretos!"));
    }
    
    @PostMapping("/usuarios")
    public ResponseEntity<String> cadastrar(@RequestBody Usuario usuario) {
        usuario.setRole("USER");
        usuarioRepository.save(usuario);
        return ResponseEntity.ok("Usuário cadastrado com sucesso.");
    }
    
    @GetMapping("/usuarios")
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }
}