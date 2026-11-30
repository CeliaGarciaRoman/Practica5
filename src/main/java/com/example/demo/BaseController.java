package com.example.demo;

import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/base")
public class BaseController {

	// Indica si el ciclo UV está activo; se actualiza al iniciar o detener la desinfección.
	private final AtomicBoolean desinfeccionActiva = new AtomicBoolean(false);

	@GetMapping
	public EstadoBase consultarEstado() {
		return new EstadoBase(desinfeccionActiva.get());
	}

	@PostMapping("/desinfeccion")
	public EstadoBase iniciarDesinfeccion() {
		desinfeccionActiva.set(true);
		return consultarEstado();
	}

	@DeleteMapping("/desinfeccion")
	public EstadoBase detenerDesinfeccion() {
		desinfeccionActiva.set(false);
		return consultarEstado();
	}

	public record EstadoBase(boolean desinfeccionActiva) {
	}
}
