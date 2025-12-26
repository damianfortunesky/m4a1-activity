package com.m4a1.activity.servicio;

import com.m4a1.activity.dominio.Orden;
import com.m4a1.activity.notificacion.ServicioNotificacion;
import com.m4a1.activity.repositorio.RepositorioOrdenes;
import org.springframework.stereotype.Service;

@Service
public class GestorOrdenes {

    private final RepositorioOrdenes repositorioOrdenes;
    private final ServicioNotificacion servicioNotificacion;

    public GestorOrdenes(RepositorioOrdenes repositorioOrdenes,
                         ServicioNotificacion servicioNotificacion) {
        this.repositorioOrdenes = repositorioOrdenes;
        this.servicioNotificacion = servicioNotificacion;
    }

    public void ejecutar(Orden orden) {
        orden.procesar();
        repositorioOrdenes.guardar(orden);
        servicioNotificacion.notificar(orden);
    }
}