package com.m4a1.activity.controller;

import com.m4a1.activity.dominio.Orden;
import com.m4a1.activity.dominio.OrdenEstandar;
import com.m4a1.activity.dominio.OrdenSoloLectura;
import com.m4a1.activity.servicio.GestorOrdenes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrdenController {

    private final GestorOrdenes gestorOrdenes;

    public OrdenController(GestorOrdenes gestorOrdenes) {
        this.gestorOrdenes = gestorOrdenes;
    }

    @GetMapping("/orden/estandar")
    public String ordenEstandar() {
        Orden orden = new OrdenEstandar();
        gestorOrdenes.ejecutar(orden);
        return "Orden estándar ejecutada";
    }

    @GetMapping("/orden/solo-lectura")
    public String ordenSoloLectura() {
        Orden orden = new OrdenSoloLectura();
        gestorOrdenes.ejecutar(orden);
        return "Orden solo lectura ejecutada";
    }
}
