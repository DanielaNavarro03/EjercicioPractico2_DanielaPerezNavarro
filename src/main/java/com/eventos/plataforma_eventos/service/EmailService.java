package com.eventos.plataforma_eventos.service;

import com.eventos.plataforma_eventos.domain.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void enviarCorreoBienvenida(Usuario usuario) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(usuario.getEmail());
        mensaje.setSubject("¡Bienvenido a EventosPlus!");
        mensaje.setText("Hola " + usuario.getNombre() + ",\n\n" +
                        "Tu cuenta ha sido creada exitosamente en nuestra plataforma de reservas de eventos.\n\n" +
                        "Ahora puedes iniciar sesión y comenzar a explorar nuestros eventos.\n\n" +
                        "¡Gracias por unirte!\n\n" +
                        "Saludos,\n" +
                        "Equipo EventosPlus");
        
        mailSender.send(mensaje);
    }
}