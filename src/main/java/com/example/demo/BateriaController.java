package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bateria")
public class BateriaController {

    // Porcentaje inicial de bateria del cepillo
    private int porcentaje = 50;

    // Consultar el porcentaje de bateria
    @GetMapping
    public String consultarBateria() {
        return "La bateria del cepillo esta al " + porcentaje + "%";
    }

    // Simular la carga completa del cepillo
    @PostMapping("/cargar")
    public String cargarBateria() {
        porcentaje = 100;
        return "Bateria cargada al 100%";
    }
    // Simular un uso del cepillo, que gasta un 10% de batería
@PostMapping("/usar")
public String usarCepillo() {
    porcentaje = Math.max(0, porcentaje - 10);
    return "Cepillo usado. Bateria al " + porcentaje + "%";
}
}
