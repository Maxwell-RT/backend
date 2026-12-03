package com.Gato.backend.config; // <--- CAMBIAR por el paquete de tu proyecto


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.Gato.backend.model.Rol;
import com.Gato.backend.repository.RolRepository;

import com.Gato.backend.model.Usuario;
import com.Gato.backend.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;


//[FASE 5] Descomentar estos 3 imports cuando Spring Security esté configurado
@Component
public class DataInitializer implements CommandLineRunner {

    

    // //DataInitializer(PasswordEncoder passwordEncoder) {
    //     this.passwordEncoder = passwordEncoder;
    // }

    // [FASE 5] Descomentar estos 2 atributos
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolRepository rolRepository;
    // [FASE 1] Comentar este constructor al pasar a la Fase 5
//     public DataInitializer(RolRepository rolRepository) {
//     this.rolRepository = rolRepository;
// } 

    // [FASE 5] Descomentar este constructor (y comentar el de arriba)
    
    public DataInitializer(
            RolRepository rolRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.rolRepository = rolRepository;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }
    

    @Override
    public void run(String... args) {
        // <--- MODIFICAR si tu proyecto usa otros roles (siempre con prefijo ROLE_)
        crearRolSiNoExiste("ROLE_CLIENTE");
        Rol rolAdmin = crearRolSiNoExiste("ROLE_ADMIN");

        // [FASE 5] Descomentar este bloque para crear el usuario ADMIN de prueba
        
        if (!usuarioRepository.existsByCorreo("admin@tuproyecto.cl")) {
            Usuario admin = new Usuario(
                    "Administrador",
                    "admin@tuproyecto.cl",
                    "11111111-1",
                    passwordEncoder.encode("admin123")
            );
            admin.getRoles().add(rolAdmin);
            usuarioRepository.save(admin);
        }
        
    }

    private Rol crearRolSiNoExiste(String nombre) {
        return rolRepository.findByNombre(nombre)
                .orElseGet(() -> rolRepository.save(new Rol(nombre)));
    }
}