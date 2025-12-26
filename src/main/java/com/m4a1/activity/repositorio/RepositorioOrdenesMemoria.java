package com.m4a1.activity.repositorio;

import com.m4a1.activity.dominio.Orden;
import org.springframework.stereotype.Repository;

@Repository
public class RepositorioOrdenesMemoria implements RepositorioOrdenes {

    @Override
    public void guardar(Orden orden) {
        System.out.println("Guardando orden en memoria");
    }
}