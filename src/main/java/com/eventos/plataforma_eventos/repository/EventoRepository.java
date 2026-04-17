package com.eventos.plataforma_eventos.repository;

import com.eventos.plataforma_eventos.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    
    List<Evento> findByActivo(Boolean activo);
    
    @Query("SELECT e FROM Evento e WHERE e.fecha BETWEEN :fechaInicio AND :fechaFin")
    List<Evento> findEventosEntreFechas(@Param("fechaInicio") LocalDate fechaInicio, 
                                         @Param("fechaFin") LocalDate fechaFin);
    
    @Query("SELECT e FROM Evento e WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :termino, '%'))")
    List<Evento> buscarPorNombreParcial(@Param("termino") String termino);
    
    long countByActivoTrue();
}