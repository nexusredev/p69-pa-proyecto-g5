package model;

import java.io.Serializable;

public class Departamento implements Serializable {

    private static final long serialVersionUID = 1L;

    private String numero;
    private String torre;
    private double alicuotaBase;
    private boolean ocupado;

    public Departamento(String numero, String torre,
            double alicuotaBase, boolean ocupado) {
        this.numero = numero;
        this.torre = torre;
        this.alicuotaBase = alicuotaBase;
        this.ocupado = ocupado;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getTorre() {
        return torre;
    }

    public void setTorre(String torre) {
        this.torre = torre;
    }

    public double getAlicuotaBase() {
        return alicuotaBase;
    }

    public void setAlicuotaBase(double alicuotaBase) {
        this.alicuotaBase = alicuotaBase;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }
}