package com.eventos.plataforma_eventos.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RedireccionController {
    
    @GetMapping("/redireccionar")
    public String redireccionarPorRol() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        for (GrantedAuthority authority : auth.getAuthorities()) {
            String rol = authority.getAuthority();
            if (rol.equals("ROLE_ADMIN")) {
                return "redirect:/admin/dashboard";
            } else if (rol.equals("ROLE_ORGANIZADOR")) {
                return "redirect:/eventos/lista";
            } else if (rol.equals("ROLE_CLIENTE")) {
                return "redirect:/eventos/lista";
            }
        }
        return "redirect:/login";
    }
    
    @GetMapping("/")
    public String index() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
            return redireccionarPorRol();
        }
        return "redirect:/login";
    }
}