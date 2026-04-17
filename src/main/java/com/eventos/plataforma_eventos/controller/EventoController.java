package com.eventos.plataforma_eventos.controller;

import com.eventos.plataforma_eventos.domain.Evento;
import com.eventos.plataforma_eventos.service.EventoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/eventos")
public class EventoController {
    
    @Autowired
    private EventoService eventoService;
    
    @GetMapping("/lista")
    public String listarEventos(Model model) {
        model.addAttribute("listaEventos", eventoService.listarTodos());
        return "eventos/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("evento", new Evento());
        return "eventos/formulario";
    }
    
    @PostMapping("/guardar")
    public String guardarEvento(@ModelAttribute Evento evento, RedirectAttributes redirectAttributes) {
        eventoService.guardar(evento);
        redirectAttributes.addFlashAttribute("mensajeExito", "Evento creado correctamente");
        return "redirect:/eventos/lista";
    }
    
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Evento evento = eventoService.buscarPorId(id).orElse(null);
        model.addAttribute("evento", evento);
        return "eventos/formulario";
    }
    
    @PostMapping("/actualizar/{id}")
    public String actualizarEvento(@PathVariable Long id, @ModelAttribute Evento evento,
                                    RedirectAttributes redirectAttributes) {
        evento.setId(id);
        eventoService.guardar(evento);
        redirectAttributes.addFlashAttribute("mensajeExito", "Evento actualizado correctamente");
        return "redirect:/eventos/lista";
    }
    
    @GetMapping("/eliminar/{id}")
    public String eliminarEvento(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        eventoService.eliminar(id);
        redirectAttributes.addFlashAttribute("mensajeExito", "Evento eliminado correctamente");
        return "redirect:/eventos/lista";
    }
    
    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Evento evento = eventoService.buscarPorId(id).orElse(null);
        model.addAttribute("evento", evento);
        return "eventos/detalle";
    }
}