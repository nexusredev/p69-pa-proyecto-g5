package model;
import java.io.Serializable;

public class Alicuota implements Serializable{
	private static final long serialVersionUID = 1L;

    private String idAlicuota;
    private String numeroDepartamento;
    private String mesAnio;
    private double montoBase;
    private double saldoPendiente;
    private boolean pagada;

    public Alicuota(String idAlicuota, String numeroDepartamento, String mesAnio, double montoBase) {
        this.idAlicuota = idAlicuota;
        this.numeroDepartamento = numeroDepartamento;
        this.mesAnio = mesAnio;
        this.montoBase = montoBase;
        this.saldoPendiente = montoBase;
        this.pagada = (montoBase <= 0);
    }

    public void registrarAbono(double monto) {
        if (monto > 0 && !pagada) {
            this.saldoPendiente -= monto;
            if (this.saldoPendiente <= 0.001) { 
                this.saldoPendiente = 0.0;
                this.pagada = true;
            }
        }
    }

    public String getIdAlicuota() {
        return idAlicuota;
    }

    public void setIdAlicuota(String idAlicuota) {
        this.idAlicuota = idAlicuota;
    }

    public String getNumeroDepartamento() {
        return numeroDepartamento;
    }

    public void setNumeroDepartamento(String numeroDepartamento) {
        this.numeroDepartamento = numeroDepartamento;
    }

    public String getMesAnio() {
        return mesAnio;
    }

    public void setMesAnio(String mesAnio) {
        this.mesAnio = mesAnio;
    }

    public double getMontoBase() {
        return montoBase;
    }

    public void setMontoBase(double montoBase) {
        this.montoBase = montoBase;
    }

    public double getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(double saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public boolean isPagada() {
        return pagada;
    }

    public void setPagada(boolean pagada) {
        this.pagada = pagada;
    }
}
