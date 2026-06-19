package com.locadora;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LocadoraApplication {
    public static void main(String[] args) {
        SpringApplication.run(LocadoraApplication.class, args);
        System.out.println("");
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     🎮 Locadora de Video Games - Sistema Rodando! 🎮     ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  📍 API: http://localhost:8080/api                       ║");
        System.out.println("║  📊 H2 Console: http://localhost:8080/h2-console         ║");
        System.out.println("║  👤 Admin: admin@locadora.com / admin123                 ║");
        System.out.println("║  👤 User: joao@email.com / 123456                        ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  ⚠️  SISTEMA COM VULNERABILIDADES INTENCIONAIS! ⚠️       ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println("");
    }
}