package com.locadora.repositories;

import com.locadora.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Método gerado automaticamente pelo Spring de forma segura
    Optional<Usuario> findByEmail(String email);
    
    // Método de login seguro
    Optional<Usuario> findByEmailAndSenha(String email, String senha);
}