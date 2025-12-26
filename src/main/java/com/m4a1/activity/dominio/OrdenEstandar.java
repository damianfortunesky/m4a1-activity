package com.m4a1.activity.dominio;

public class OrdenEstandar implements Orden {

    @Override
    public void procesar() {
        System.out.println("Procesando orden estándar");
    }
}