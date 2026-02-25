package com.proyecto.springboot.DTO;

// ====================================================================
// DTO para el formato de los errores
// ====================================================================

public class FormatoErroresDTO {
    private String error;
    private String code;

    public FormatoErroresDTO(String error, String code) {
        this.error = error;
        this.code = code;
    }

    public String getError() { return error; }
    public String getCode() { return code; }
}