package com.m4a1.activity.controller;

import com.m4a1.activity.dto.InfoAplicacion;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public InfoAplicacion index() {

        return new InfoAplicacion(
            "APP OK",
            LocalDateTime.now(),
            "Demo académica para aplicar principios SOLID con Spring Boot",
            List.of(
                    "GET /orden/estandar",
                    "GET /orden/solo-lectura"
            ),
            "/src/main/java/com/m4a1/activity/ActivityApplication.java",
            "mvn spring-boot:run"
    );
    }
}