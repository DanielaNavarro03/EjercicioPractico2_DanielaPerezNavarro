package com.eventos.plataforma_eventos.service;

import com.eventos.plataforma_eventos.domain.Evento;
import com.eventos.plataforma_eventos.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EventoService {
    
    @Autowired
    private EventoRepository eventoRepository;
    
    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }
    
    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }
    
    public Evento guardar(Evento evento) {
        return eventoRepository.save(evento);
    }
    
    public void eliminar(Long id) {
        eventoRepository.deleteById(id);
    }
    
    public List<Evento> buscarPorEstado(Boolean activo) {
        return eventoRepository.findByActivo(activo);
    }
    
    public List<Evento> buscarPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return eventoRepository.findEventosEntreFechas(inicio, fin);
    }
    
    public List<Evento> buscarPorNombreParcial(String termino) {
        return eventoRepository.buscarPorNombreParcial(termino);
    }
    
    public long contarEventosActivos() {
        return eventoRepository.countByActivoTrue();
    }
}