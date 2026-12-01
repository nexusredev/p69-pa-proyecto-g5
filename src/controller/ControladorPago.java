package controller;

import java.util.ArrayList;
import java.util.List;
import model.Alicuota;
import model.Departamento;
import model.Pago;
import model.RepositorioGenerico;
import model.Residente;

public class ControladorPago {
	private RepositorioGenerico<Alicuota> repoAlicuotas;
    private RepositorioGenerico<Pago> repoPagos;
    private RepositorioGenerico<Departamento> repoDepartamentos;
    private RepositorioGenerico<Residente> repoResidentes;

    public ControladorPago() {
        this.repoAlicuotas = new RepositorioGenerico<>("alicuotas.dat");
        this.repoPagos = new RepositorioGenerico<>("pagos.dat");
        this.repoDepartamentos = new RepositorioGenerico<>("departamentos.dat");
        this.repoResidentes = new RepositorioGenerico<>("residentes.dat");
    }

    public void generarAlicuota(Alicuota a) {
        if (a != null) {
            repoAlicuotas.agregar(a);
        }
    }

    public boolean procesarPago(Pago p) {
        if (p == null || p.getMontoPagado() <= 0) {
            return false;
        }

        List<Alicuota> lista = repoAlicuotas.obtenerTodos();
        for (int i = 0; i < lista.size(); i++) {
            Alicuota alicuota = lista.get(i);
            if (alicuota.getIdAlicuota().equalsIgnoreCase(p.getIdAlicuota())) {
                if (alicuota.isPagada() || p.getMontoPagado() > alicuota.getSaldoPendiente()) {
                    return false;
                }
                alicuota.registrarAbono(p.getMontoPagado());
                repoAlicuotas.actualizar(i, alicuota);
                repoPagos.agregar(p);
                return true;
            }
        }
        return false;
    }

    public List<Alicuota> listarAlicuotas() {
        return repoAlicuotas.obtenerTodos();
    }

    public List<Alicuota> listarAlicuotasPorDepartamento(String numeroDepto) {
        List<Alicuota> filtradas = new ArrayList<>();
        for (Alicuota a : repoAlicuotas.obtenerTodos()) {
            if (a.getNumeroDepartamento().equalsIgnoreCase(numeroDepto)) {
                filtradas.add(a);
            }
        }
        return filtradas;
    }

    public List<Pago> listarPagos() {
        return repoPagos.obtenerTodos();
    }

    public List<Departamento> listarDepartamentos() {
        return repoDepartamentos.obtenerTodos();
    }

    public String obtenerNombreResidentePorDepto(String numeroDepto) {
        for (Residente r : repoResidentes.obtenerTodos()) {
            if (r.getNumeroDepartamento().equalsIgnoreCase(numeroDepto)) {
                return r.getNombres();
            }
        }
        return "Sin residente asignado";
    }
}
