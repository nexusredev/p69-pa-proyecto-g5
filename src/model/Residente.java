package model;

import java.io.Serializable;

public class Residente implements Serializable {

    private static final long serialVersionUID = 1L;

    private String cedula;
    private String nombres;
    private String telefono;
    private String correo;
    private String numeroDepartamento;

    public Residente(String cedula, String nombres,
            String telefono, String correo,
            String numeroDepartamento) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.telefono = telefono;
        this.correo = correo;
        this.numeroDepartamento = numeroDepartamento;
    }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getNumeroDepartamento() { return numeroDepartamento; }
    public void setNumeroDepartamento(String numeroDepartamento) {
        this.numeroDepartamento = numeroDepartamento;
    }
}