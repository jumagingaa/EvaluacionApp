package uteq.edu.ec.evaluacion.config;

import uteq.edu.ec.evaluacion.entity.Usuario;
import uteq.edu.ec.evaluacion.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initAdmin(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                Usuario usuario = new Usuario();
                usuario.setUsername("admin");
                usuario.setPasswordHash(passwordEncoder.encode("Admin*2026"));
                usuario.setRol("ADMIN");
                usuarioRepository.save(usuario);
            }
        };
    }
}