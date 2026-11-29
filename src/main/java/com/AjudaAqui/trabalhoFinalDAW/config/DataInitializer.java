package com.AjudaAqui.trabalhoFinalDAW.config;

import com.AjudaAqui.trabalhoFinalDAW.model.Papel;
import com.AjudaAqui.trabalhoFinalDAW.model.Usuario;
import com.AjudaAqui.trabalhoFinalDAW.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario(null, "Administrador do Sistema", "admin",
                    passwordEncoder.encode("123456"), Papel.ADMIN, true);

            Usuario operador = new Usuario(null, "Operador de Balcão", "operador",
                    passwordEncoder.encode("123456"), Papel.OPERADOR, true);

            usuarioRepository.save(admin);
            usuarioRepository.save(operador);
        }
    }
}