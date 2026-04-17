package com.eventos.plataforma_eventos.controller;

import com.eventos.plataforma_eventos.domain.Evento;
import com.eventos.plataforma_eventos.domain.Usuario;
import com.eventos.plataforma_eventos.service.EventoService;
import com.eventos.plataforma_eventos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {
    
    @Autowired
    private EventoService eventoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping("/eventos")
    public String mostrarConsultasEventos(Model model) {
        model.addAttribute("eventosActivos", eventoService.buscarPorEstado(true));
        model.addAttribute("totalActivos", eventoService.contarEventosActivos());
        return "consultas/eventos";
    }
    
    @GetMapping("/eventos/estado")
    public String consultarPorEstado(@RequestParam Boolean activo, Model model) {
        List<Evento> eventos = eventoService.buscarPorEstado(activo);
        model.addAttribute("resultados", eventos);
        model.addAttribute("tipoConsulta", "Eventos " + (activo ? "activos" : "inactivos"));
        model.addAttribute("total", eventos.size());
        return "consultas/resultados";
    }
    
    @GetMapping("/eventos/rango")
    public String consultarPorRangoFechas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin,
            Model model) {
        List<Evento> eventos = eventoService.buscarPorRangoFechas(inicio, fin);
        model.addAttribute("resultados", eventos);
        model.addAttribute("tipoConsulta", "Eventos entre " + inicio + " y " + fin);
        model.addAttribute("total", eventos.size());
        return "consultas/resultados";
    }
    
    @GetMapping("/eventos/nombre")
    public String consultarPorNombre(@RequestParam String termino, Model model) {
        List<Evento> eventos = eventoService.buscarPorNombreParcial(termino);
        model.addAttribute("resultados", eventos);
        model.addAttribute("tipoConsulta", "Eventos que contienen: " + termino);
        model.addAttribute("total", eventos.size());
        return "consultas/resultados";
    }
    
    @GetMapping("/usuarios/rol")
    public String consultarUsuariosPorRol(@RequestParam String rol, Model model) {
        List<Usuario> usuarios = usuarioService.buscarPorRol(rol);
        model.addAttribute("usuariosResultados", usuarios);
        model.addAttribute("tipoConsulta", "Usuarios con rol: " + rol);
        model.addAttribute("total", usuarios.size());
        return "consultas/usuariosResultados";
    }
}