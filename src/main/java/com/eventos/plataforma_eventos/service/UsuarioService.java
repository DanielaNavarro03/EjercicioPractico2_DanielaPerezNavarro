package com.eventos.plataforma_eventos.service;

import com.eventos.plataforma_eventos.domain.Rol;
import com.eventos.plataforma_eventos.domain.Usuario;
import com.eventos.plataforma_eventos.dto.UsuarioRegistroDTO;
import com.eventos.plataforma_eventos.repository.RolRepository;
import com.eventos.plataforma_eventos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private RolRepository rolRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private EmailService emailService;
    
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
    
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }
    
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
    
    public Usuario registrarUsuario(UsuarioRegistroDTO registroDTO) {
        Usuario usuario = new Usuario();
        usuario.setNombre(registroDTO.getNombreCompleto());
        usuario.setEmail(registroDTO.getCorreoElectronico());
        usuario.setPassword(passwordEncoder.encode(registroDTO.getClaveAcceso()));
        usuario.setActivo(true);
        
        Optional<Rol> rolOpt = rolRepository.findById(registroDTO.getIdRol());
        rolOpt.ifPresent(usuario::setRol);
        
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        
        emailService.enviarCorreoBienvenida(usuarioGuardado);
        
        return usuarioGuardado;
    }
    
    public Usuario actualizarUsuario(Long id, UsuarioRegistroDTO registroDTO) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            usuario.setNombre(registroDTO.getNombreCompleto());
            usuario.setEmail(registroDTO.getCorreoElectronico());
            
            if (registroDTO.getClaveAcceso() != null && !registroDTO.getClaveAcceso().isEmpty()) {
                usuario.setPassword(passwordEncoder.encode(registroDTO.getClaveAcceso()));
            }
            
            Optional<Rol> rolOpt = rolRepository.findById(registroDTO.getIdRol());
            rolOpt.ifPresent(usuario::setRol);
            
            return usuarioRepository.save(usuario);
        }
        return null;
    }
    
    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
    
    public List<Usuario> buscarPorRol(String nombreRol) {
        return usuarioRepository.findUsuariosByRolNombre(nombreRol);
    }
    
    public long contarUsuariosActivos() {
        return usuarioRepository.countByActivoTrue();
    }
}