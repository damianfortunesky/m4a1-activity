package com.m4a1.activity.notificacion;

import com.m4a1.activity.dominio.Orden;

public interface ServicioNotificacion {
    void notificar(Orden orden);
}