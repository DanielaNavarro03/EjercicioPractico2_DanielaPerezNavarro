package com.eventos.plataforma_eventos.service;

import com.eventos.plataforma_eventos.domain.Rol;
import com.eventos.plataforma_eventos.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RolService {
    
    @Autowired
    private RolRepository rolRepository;
    
    public List<Rol> listarTodos() {
        return rolRepository.findAll();
    }
    
    public Optional<Rol> buscarPorId(Long id) {
        return rolRepository.findById(id);
    }
    
    public Rol guardar(Rol rol) {
        return rolRepository.save(rol);
    }
    
    public void eliminar(Long id) {
        rolRepository.deleteById(id);
    }
    
    public Optional<Rol> buscarPorNombre(String nombre) {
        return rolRepository.findByNombre(nombre);
    }
}