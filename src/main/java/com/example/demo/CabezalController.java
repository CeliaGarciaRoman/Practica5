package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cabezal")
public class CabezalController {

        // Días que se recomienda usar un cabezal antes de cambiarlo// Los dentistas recomiendan cambiar el cabezal cada 3 meses (90 días),
        // porque las cerdas se desgastan y dejan de limpiar bien
    private static final int DIAS_MAXIMOS = 90;

    // Días que lleva en uso el cabezal actual
    private int diasUso = 80;

        // Consultar los días de uso y si hay que cambiar el cabezal
    @GetMapping
    public String consultarCabezal() {
        if (diasUso >= DIAS_MAXIMOS) {
            return "El cabezal lleva " + diasUso + " dias. Necesita cambio.";
        }
        return "El cabezal lleva " + diasUso + " dias. Quedan " + (DIAS_MAXIMOS - diasUso) + " dias para cambiarlo.";
    }

        // Registrar que se ha puesto un cabezal nuevo
    @PostMapping("/cambiar")
    public String cambiarCabezal() {
        diasUso = 0;
        return "Cabezal nuevo colocado. Dias de uso: 0";
    }
}

