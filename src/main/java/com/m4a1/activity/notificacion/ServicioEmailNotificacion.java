package com.m4a1.activity.notificacion;

import com.m4a1.activity.dominio.Orden;
import org.springframework.stereotype.Service;

@Service
public class ServicioEmailNotificacion implements ServicioNotificacion {

    @Override
    public void notificar(Orden orden) {
        System.out.println("Enviando notificación por email");
    }
}
