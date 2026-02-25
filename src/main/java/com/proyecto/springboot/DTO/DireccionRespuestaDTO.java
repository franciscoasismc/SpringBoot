package com.proyecto.springboot.DTO;

// ====================================================================
// Transporta datos entre capas sin exponer a la entidad Direccion
// ====================================================================

/* ENDPOINTS QUE LO USAN:
    GET /usuarios/{username}/direcciones
    GET /direcciones
 */

public class DireccionRespuestaDTO {

    private long idDireccion;
    private String calle;
    private int numero;
    private String codPostal;
    private String municipio;
    private String provincia;

    public DireccionRespuestaDTO(long idDireccion, String calle, int numero, String codPostal, String municipio, String provincia) {
        this.idDireccion = idDireccion;
        this.calle = calle;
        this.numero = numero;
        this.codPostal = codPostal;
        this.municipio = municipio;
        this.provincia = provincia;
    }

    public long getIdDireccion() { return idDireccion; }

    public void setIdDireccion(long idDireccion) { this.idDireccion = idDireccion; }

    public String getCalle() { return calle; }

    public void setCalle(String calle) { this.calle = calle; }

    public int getNumero() { return numero; }

    public void setNumero(int numero) { this.numero = numero; }

    public String getCodPostal() { return codPostal; }

    public void setCodPostal(String codPostal) { this.codPostal = codPostal; }

    public String getMunicipio() { return municipio; }

    public void setMunicipio(String municipio) { this.municipio = municipio; }

    public String getProvincia() { return provincia; }

    public void setProvincia(String provincia) { this.provincia = provincia; }
}