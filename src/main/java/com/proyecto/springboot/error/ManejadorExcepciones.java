package com.proyecto.springboot.error;

import com.proyecto.springboot.DTO.FormatoErroresDTO;
import com.proyecto.springboot.error.excepciones.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// ====================================================================
// Maneja la transformación de excepciones en respuestas HTTP
// ====================================================================

@RestControllerAdvice
public class ManejadorExcepciones {
    @ExceptionHandler({PeticionIncorrectaException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public FormatoErroresDTO errorBadRequest(PeticionIncorrectaException e){
        return new FormatoErroresDTO(e.getMessage(), "BAD_REQUEST");}

    @ExceptionHandler({NoAutorizadoException.class})
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public FormatoErroresDTO errorUnauthorized(NoAutorizadoException e){
        return new FormatoErroresDTO(e.getMessage(), "UNAUTHORIZED");}

    @ExceptionHandler({AccesoDenegadoException.class})
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public FormatoErroresDTO errorForbidden(AccesoDenegadoException e){
        return new FormatoErroresDTO(e.getMessage(), "FORBIDDEN");}

    @ExceptionHandler({NoEncontradoException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public FormatoErroresDTO errorNotFound(NoEncontradoException e){
        return new FormatoErroresDTO(e.getMessage(), "NOT_FOUND");}

    @ExceptionHandler({ContenidoImprocesableException.class})
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public FormatoErroresDTO errorUnprocessableContent(ContenidoImprocesableException e){
        return new FormatoErroresDTO(e.getMessage(), "UNPROCESSABLE_CONTENT");}

    @ExceptionHandler({Exception.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public FormatoErroresDTO errorInternalServer(Exception e){
        return new FormatoErroresDTO(e.getMessage(), "INTERNAL_SERVER_ERROR");}
}