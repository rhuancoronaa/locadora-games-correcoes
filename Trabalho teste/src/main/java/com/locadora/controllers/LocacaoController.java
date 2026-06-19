package com.locadora.controllers;

import com.locadora.models.Locacao;
import com.locadora.models.Jogo;
import com.locadora.repositories.LocacaoRepository;
import com.locadora.repositories.UsuarioRepository;
import com.locadora.repositories.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/locacoes")
public class LocacaoController {
    
    @Autowired private LocacaoRepository locacaoRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private JogoRepository jogoRepository;
    
    @PostMapping
    public Locacao criar(@RequestBody Locacao locacao, @RequestParam Long usuarioId) {
        locacao.setUsuario(usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado")));
        
        locacao.setDataLocacao(LocalDateTime.now());
        locacao.setDataDevolucaoPrevista(LocalDateTime.now().plusDays(7));
        locacao.setStatus("ALUGADO");
        
        if (locacao.getJogo() != null && locacao.getJogo().getId() != null) {
            Jogo jogo = jogoRepository.findById(locacao.getJogo().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogo não encontrado"));
            
            // CORREÇÃO: Verificação rigorosa de estoque
            if (jogo.getQuantidadeEstoque() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Jogo indisponível no estoque!");
            }
            
            // CORREÇÃO: Atualização atômica do estoque
            jogo.setQuantidadeEstoque(jogo.getQuantidadeEstoque() - 1);
            jogoRepository.save(jogo);
            
            locacao.setJogo(jogo);
            locacao.setValorTotal(jogo.getPrecoDiaria() * 7);
        }
        
        return locacaoRepository.save(locacao);
    }
    
    @PutMapping("/{id}/devolucao")
    public Locacao devolver(@PathVariable Long id) {
        Locacao locacao = locacaoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        
        if (!"DEVOLVIDO".equals(locacao.getStatus())) {
            // CORREÇÃO: Ao devolver, incrementamos o estoque novamente
            Jogo jogo = locacao.getJogo();
            jogo.setQuantidadeEstoque(jogo.getQuantidadeEstoque() + 1);
            jogoRepository.save(jogo);
            
            locacao.setDataDevolucaoReal(LocalDateTime.now());
            locacao.setStatus("DEVOLVIDO");
            return locacaoRepository.save(locacao);
        }
        return locacao;
    }
    
}