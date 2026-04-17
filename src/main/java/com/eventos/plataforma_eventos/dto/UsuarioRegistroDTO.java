package com.eventos.plataforma_eventos.dto;

public class UsuarioRegistroDTO {
    
    private String nombreCompleto;
    private String correoElectronico;
    private String claveAcceso;
    private Long idRol;
    
  
    public UsuarioRegistroDTO() {}
    
   
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public String getCorreoElectronico() {
        return correoElectronico;
    }
    
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    public String getClaveAcceso() {
        return claveAcceso;
    }
    
    public void setClaveAcceso(String claveAcceso) {
        this.claveAcceso = claveAcceso;
    }
    
    public Long getIdRol() {
        return idRol;
    }
    
    public void setIdRol(Long idRol) {
        this.idRol = idRol;
    }
}