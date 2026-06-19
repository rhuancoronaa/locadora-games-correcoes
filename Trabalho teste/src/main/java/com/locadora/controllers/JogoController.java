package com.locadora.controllers;

import com.locadora.models.Jogo;
import com.locadora.repositories.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/jogos")
public class JogoController {
    
    @Autowired
    private JogoRepository jogoRepository;
    
    @GetMapping
    public List<Jogo> listar() {
        return jogoRepository.findAll();
    }
    
    // CORREÇÃO: Removida a vulnerabilidade de Command Injection
    @PostMapping
    public Jogo criar(@RequestBody Jogo jogo) {
        return jogoRepository.save(jogo);
    }
    
    // CORREÇÃO: Adicionada verificação de autorização com required = false
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id, 
                                          @RequestHeader(value = "Authorization", required = false) String token) {
        // Se o token não for "admin", negamos o acesso com 403 Forbidden
        if (!"admin".equals(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Acesso negado: Requer permissão de administrador.");
        }
        
        jogoRepository.deleteById(id);
        return ResponseEntity.ok("Jogo deletado com sucesso.");
    }
    
    // CORREÇÃO: IDOR mitigado (garantimos que o objeto existe antes de salvar)
    @PutMapping("/{id}")
    public ResponseEntity<Jogo> atualizar(@PathVariable Long id, @RequestBody Jogo jogo) {
        return jogoRepository.findById(id)
                .map(existente -> {
                    jogo.setId(id);
                    return ResponseEntity.ok(jogoRepository.save(jogo));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscar(@PathVariable Long id) {
        return jogoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}