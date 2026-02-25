package com.proyecto.springboot.error.excepciones;

// ====================================================================================
// Excepción personalizada que permite recibir un mensaje de error personalizado
// ====================================================================================

public class ContenidoImprocesableException extends RuntimeException {
    public ContenidoImprocesableException(String message) {
        super(message);
    }
}