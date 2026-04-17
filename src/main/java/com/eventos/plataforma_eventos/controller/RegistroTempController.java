package com.eventos.plataforma_eventos.controller;

import com.eventos.plataforma_eventos.domain.Rol;
import com.eventos.plataforma_eventos.domain.Usuario;
import com.eventos.plataforma_eventos.repository.RolRepository;
import com.eventos.plataforma_eventos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/temp")
public class RegistroTempController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @GetMapping("/crear-admin")
    @ResponseBody
    public String crearAdmin() {
        try {
            
            Rol rolAdmin = rolRepository.findById(1L).orElse(null);
            
            if (rolAdmin == null) {
                return "Error: No existe el rol ADMIN. Primero ejecuta el script SQL.";
            }
            
            
            if (usuarioRepository.findByEmail("nuevo_admin@email.com").isPresent()) {
                return "Error: El usuario ya existe. Prueba con otro email.";
            }
            
            
            Usuario admin = new Usuario();
            admin.setNombre("Administrador Nuevo");
            admin.setEmail("nuevo_admin@email.com");
            admin.setPassword(passwordEncoder.encode("12345"));
            admin.setRol(rolAdmin);
            admin.setActivo(true);
            
            usuarioRepository.save(admin);
            
            return "Usuario ADMIN creado exitosamente! Email: nuevo_admin@email.com, Password: 12345";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}