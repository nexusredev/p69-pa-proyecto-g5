package model;
import java.io.Serializable;

public class Pago implements Serializable{
	private static final long serialVersionUID = 1L;

    private String idPago;
    private String idAlicuota;
    private String fechaPago;
    private double montoPagado;
    private String metodoPago;

    public Pago(String idPago, String idAlicuota, String fechaPago, double montoPagado, String metodoPago) {
        this.idPago = idPago;
        this.idAlicuota = idAlicuota;
        this.fechaPago = fechaPago;
        this.montoPagado = montoPagado;
        this.metodoPago = metodoPago;
    }

    public String getIdPago() {
        return idPago;
    }

    public void setIdPago(String idPago) {
        this.idPago = idPago;
    }

    public String getIdAlicuota() {
        return idAlicuota;
    }

    public void setIdAlicuota(String idAlicuota) {
        this.idAlicuota = idAlicuota;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(double montoPagado) {
        this.montoPagado = montoPagado;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
}
