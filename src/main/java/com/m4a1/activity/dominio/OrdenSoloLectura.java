package com.m4a1.activity.dominio;

public class OrdenSoloLectura implements Orden {

    @Override
    public void procesar() {
        System.out.println("Orden de solo lectura, no se realizan cambios");
    }
}