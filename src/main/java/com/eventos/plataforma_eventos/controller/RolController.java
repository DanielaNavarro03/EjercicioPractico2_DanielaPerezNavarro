package com.eventos.plataforma_eventos.controller;

import com.eventos.plataforma_eventos.domain.Rol;
import com.eventos.plataforma_eventos.service.RolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/roles")
public class RolController {
    
    @Autowired
    private RolService rolService;
    
    @GetMapping("/lista")
    public String listarRoles(Model model) {
        model.addAttribute("listaRoles", rolService.listarTodos());
        return "roles/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute Rol rol, RedirectAttributes redirectAttributes) {
        rolService.guardar(rol);
        redirectAttributes.addFlashAttribute("mensajeExito", "Rol creado correctamente");
        return "redirect:/roles/lista";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Rol rol = rolService.buscarPorId(id).orElse(null);
        model.addAttribute("rol", rol);
        return "roles/formulario";
    }
    
    @PostMapping("/actualizar/{id}")
    public String actualizarRol(@PathVariable Long id, @ModelAttribute Rol rol, 
                                 RedirectAttributes redirectAttributes) {
        rol.setId(id);
        rolService.guardar(rol);
        redirectAttributes.addFlashAttribute("mensajeExito", "Rol actualizado correctamente");
        return "redirect:/roles/lista";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        rolService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Rol eliminado correctamente");
        return "redirect:/roles/lista";
    }
}