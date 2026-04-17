package com.eventos.plataforma_eventos.controller;

import com.eventos.plataforma_eventos.domain.Usuario;
import com.eventos.plataforma_eventos.dto.UsuarioRegistroDTO;
import com.eventos.plataforma_eventos.service.RolService;
import com.eventos.plataforma_eventos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private RolService rolService;
    
    @GetMapping("/lista")
    public String listarUsuarios(Model model) {
        List<Usuario> usuarios = usuarioService.listarTodos();
        model.addAttribute("listaParticipantes", usuarios);
        return "usuarios/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("usuarioRegistro", new UsuarioRegistroDTO());
        model.addAttribute("rolesDisponibles", rolService.listarTodos());
        return "usuarios/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute("usuarioRegistro") UsuarioRegistroDTO registroDTO,
                                  RedirectAttributes redirectAttributes) {
        usuarioService.registrarUsuario(registroDTO);
        redirectAttributes.addFlashAttribute("mensajeExito", "Usuario creado correctamente y correo enviado");
        return "redirect:/usuarios/lista";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id).orElse(null);
        if (usuario != null) {
            UsuarioRegistroDTO dto = new UsuarioRegistroDTO();
            dto.setNombreCompleto(usuario.getNombre());
            dto.setCorreoElectronico(usuario.getEmail());
            dto.setIdRol(usuario.getRol().getId());
            
            model.addAttribute("usuarioRegistro", dto);
            model.addAttribute("idUsuario", id);
            model.addAttribute("rolesDisponibles", rolService.listarTodos());
        }
        return "usuarios/formulario";
    }
    
    @PostMapping("/actualizar/{id}")
    public String actualizarUsuario(@PathVariable Long id, 
                                     @ModelAttribute("usuarioRegistro") UsuarioRegistroDTO registroDTO,
                                     RedirectAttributes redirectAttributes) {
        usuarioService.actualizarUsuario(id, registroDTO);
        redirectAttributes.addFlashAttribute("mensajeExito", "Usuario actualizado correctamente");
        return "redirect:/usuarios/lista";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        usuarioService.eliminarUsuario(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Usuario eliminado correctamente");
        return "redirect:/usuarios/lista";
    }
    
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id).orElse(null);
        model.addAttribute("persona", usuario);
        return "usuarios/detalle";
    }
}