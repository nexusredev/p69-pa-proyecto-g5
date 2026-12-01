package view;

import java.awt.Color;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import controller.ControladorDepartamento;
import controller.ControladorPago;
import model.Alicuota;
import model.Departamento;
import model.Pago;
import model.Rol;
import model.Usuario;

public class PnlAlicuotasPagos extends JPanel {

    private static final long serialVersionUID = 1L;

    private ControladorPago controlador;
    private Usuario usuarioActual;

    // Componentes Generación de Alícuota
    private JComboBox<String> cmbDepartamento;
    private JLabel lblResidenteInfo;
    private JTextField txtMesAnio;
    private JTextField txtMontoBase;
    private JButton btnGenerar;

    // Componentes Registro de Pago
    private JTextField txtIdAlicuotaPago;
    private JTextField txtMontoPagar;
    private JComboBox<String> cmbMetodoPago;
    private JButton btnPagar;

    // Tabla de Estado de Cuenta
    private JTable tblAlicuotas;

    public PnlAlicuotasPagos() {
        this(null);
    }

    public PnlAlicuotasPagos(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        this.controlador = new ControladorPago();

        setBackground(EstilosUI.FONDO_GENERAL);
        setLayout(null);

        JLabel lblTitulo = new JLabel("GESTIÓN DE ALÍCUOTAS Y PAGOS");
        lblTitulo.setFont(EstilosUI.bold(16f));
        lblTitulo.setForeground(EstilosUI.AZUL_OSCURO);
        lblTitulo.setBounds(230, 11, 320, 25);
        add(lblTitulo);

        // --- PANEL 1: GENERAR ALÍCUOTA ---
        JPanel pnlGenerar = new JPanel();
        pnlGenerar.setBackground(Color.WHITE);
        pnlGenerar.setBorder(new TitledBorder(null, "1. Generar Nueva Alícuota", TitledBorder.LEADING, TitledBorder.TOP, EstilosUI.bold(12f), EstilosUI.AZUL_OSCURO));
        pnlGenerar.setBounds(15, 45, 345, 195);
        pnlGenerar.setLayout(null);
        add(pnlGenerar);

        JLabel lblDepto = new JLabel("Departamento:");
        lblDepto.setBounds(15, 30, 100, 22);
        pnlGenerar.add(lblDepto);

        cmbDepartamento = new JComboBox<>();
        cmbDepartamento.setBounds(125, 30, 200, 22);
        cmbDepartamento.addActionListener(e -> actualizarInfoDepartamento());
        pnlGenerar.add(cmbDepartamento);

        lblResidenteInfo = new JLabel("Residente: -");
        lblResidenteInfo.setFont(EstilosUI.regular(11f));
        lblResidenteInfo.setForeground(EstilosUI.AZUL_MENU);
        lblResidenteInfo.setBounds(15, 60, 310, 20);
        pnlGenerar.add(lblResidenteInfo);

        JLabel lblMes = new JLabel("Mes / Año:");
        lblMes.setBounds(15, 90, 100, 22);
        pnlGenerar.add(lblMes);

        txtMesAnio = new JTextField("11/2026");
        txtMesAnio.setBounds(125, 90, 200, 22);
        pnlGenerar.add(txtMesAnio);

        JLabel lblMonto = new JLabel("Monto Base ($):");
        lblMonto.setBounds(15, 122, 100, 22);
        pnlGenerar.add(lblMonto);

        txtMontoBase = new JTextField();
        txtMontoBase.setBounds(125, 122, 200, 22);
        pnlGenerar.add(txtMontoBase);

        btnGenerar = new JButton("Generar Alícuota");
        btnGenerar.setBounds(125, 155, 200, 28);
        EstilosUI.estilizarBoton(btnGenerar, EstilosUI.AZUL_GUARDAR);
        btnGenerar.addActionListener(e -> generarAlicuota());
        pnlGenerar.add(btnGenerar);

        // --- PANEL 2: REGISTRAR PAGO ---
        JPanel pnlPagar = new JPanel();
        pnlPagar.setBackground(Color.WHITE);
        pnlPagar.setBorder(new TitledBorder(null, "2. Registrar Pago / Abono", TitledBorder.LEADING, TitledBorder.TOP, EstilosUI.bold(12f), EstilosUI.AZUL_OSCURO));
        pnlPagar.setBounds(375, 45, 360, 195);
        pnlPagar.setLayout(null);
        add(pnlPagar);

        JLabel lblIdAli = new JLabel("ID Alícuota:");
        lblIdAli.setBounds(15, 30, 110, 22);
        pnlPagar.add(lblIdAli);

        txtIdAlicuotaPago = new JTextField();
        txtIdAlicuotaPago.setEditable(false);
        txtIdAlicuotaPago.setBounds(130, 30, 210, 22);
        pnlPagar.add(txtIdAlicuotaPago);

        JLabel lblMontoPagar = new JLabel("Monto a Pagar ($):");
        lblMontoPagar.setBounds(15, 68, 115, 22);
        pnlPagar.add(lblMontoPagar);

        txtMontoPagar = new JTextField();
        txtMontoPagar.setBounds(130, 68, 210, 22);
        pnlPagar.add(txtMontoPagar);

        JLabel lblMetodo = new JLabel("Método de Pago:");
        lblMetodo.setBounds(15, 106, 110, 22);
        pnlPagar.add(lblMetodo);

        cmbMetodoPago = new JComboBox<>(new String[] { "Transferencia", "Efectivo", "Depósito" });
        cmbMetodoPago.setBounds(130, 106, 210, 22);
        pnlPagar.add(cmbMetodoPago);

        btnPagar = new JButton("Procesar Pago");
        btnPagar.setBounds(130, 155, 210, 28);
        EstilosUI.estilizarBoton(btnPagar, EstilosUI.VERDE_ACTUALIZAR);
        btnPagar.addActionListener(e -> procesarPago());
        pnlPagar.add(btnPagar);

        // --- TABLA DE ESTADO DE CUENTA ---
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(15, 255, 720, 180);
        add(scrollPane);

        tblAlicuotas = new JTable();
        tblAlicuotas.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID Alícuota", "Depto", "Residente", "Mes/Año", "Monto Base", "Saldo Pendiente", "Estado" }
        ) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        tblAlicuotas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrollPane.setViewportView(tblAlicuotas);

        tblAlicuotas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarAlicuotaDeTabla();
            }
        });

        cargarComboDepartamentos();
        aplicarPermisosRol();
        cargarTablaAlicuotas();
    }

    private void aplicarPermisosRol() {
        if (usuarioActual != null && usuarioActual.getRol() != Rol.ADMINISTRACION) {
            cmbDepartamento.setEnabled(false);
            txtMesAnio.setEnabled(false);
            txtMontoBase.setEnabled(false);
            btnGenerar.setEnabled(false);
            txtIdAlicuotaPago.setEnabled(false);
            txtMontoPagar.setEnabled(false);
            cmbMetodoPago.setEnabled(false);
            btnPagar.setEnabled(false);
        }
    }

    private void cargarComboDepartamentos() {
        cmbDepartamento.removeAllItems();
        ControladorDepartamento ctrlDepto = new ControladorDepartamento();
        for (Departamento d : ctrlDepto.listarDepartamentos()) {
            cmbDepartamento.addItem(d.getNumero());
        }
        actualizarInfoDepartamento();
    }

    private void actualizarInfoDepartamento() {
        if (cmbDepartamento.getSelectedItem() == null) {
            lblResidenteInfo.setText("Residente: -");
            txtMontoBase.setText("");
            return;
        }
        String numDepto = cmbDepartamento.getSelectedItem().toString();
        String nombreResidente = controlador.obtenerNombreResidentePorDepto(numDepto);
        lblResidenteInfo.setText("Residente: " + nombreResidente);

        ControladorDepartamento ctrlDepto = new ControladorDepartamento();
        for (Departamento d : ctrlDepto.listarDepartamentos()) {
            if (d.getNumero().equals(numDepto)) {
                txtMontoBase.setText(String.valueOf(d.getAlicuotaBase()));
                break;
            }
        }
    }

    private void generarAlicuota() {
        if (cmbDepartamento.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe registrar departamentos primero.");
            return;
        }
        try {
            String depto = cmbDepartamento.getSelectedItem().toString();
            String mesAnio = txtMesAnio.getText().trim();
            double monto = Double.parseDouble(txtMontoBase.getText().trim());

            if (mesAnio.isEmpty() || monto <= 0) {
                JOptionPane.showMessageDialog(this, "Ingrese un mes/año válido y un monto mayor a 0.");
                return;
            }

            String idGenerado = "ALI-" + (controlador.listarAlicuotas().size() + 101);
            Alicuota nueva = new Alicuota(idGenerado, depto, mesAnio, monto);
            controlador.generarAlicuota(nueva);

            cargarTablaAlicuotas();
            JOptionPane.showMessageDialog(this, "Alícuota " + idGenerado + " generada correctamente.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El monto base debe ser un número válido.");
        }
    }

    private void seleccionarAlicuotaDeTabla() {
        if (usuarioActual != null && usuarioActual.getRol() != Rol.ADMINISTRACION) {
            return;
        }
        int fila = tblAlicuotas.getSelectedRow();
        if (fila != -1) {
            String id = tblAlicuotas.getValueAt(fila, 0).toString();
            String saldo = tblAlicuotas.getValueAt(fila, 5).toString();
            txtIdAlicuotaPago.setText(id);
            txtMontoPagar.setText(saldo);
        }
    }

    private void procesarPago() {
        String idAlicuota = txtIdAlicuotaPago.getText().trim();
        if (idAlicuota.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una alícuota pendiente de la tabla.");
            return;
        }
        try {
            double monto = Double.parseDouble(txtMontoPagar.getText().trim());
            String metodo = cmbMetodoPago.getSelectedItem().toString();
            String fecha = LocalDate.now().toString();
            String idPago = "PAG-" + (controlador.listarPagos().size() + 1001);

            Pago pago = new Pago(idPago, idAlicuota, fecha, monto, metodo);
            if (controlador.procesarPago(pago)) {
                cargarTablaAlicuotas();
                txtIdAlicuotaPago.setText("");
                txtMontoPagar.setText("");
                JOptionPane.showMessageDialog(this, "Pago registrado exitosamente (" + idPago + ").");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo procesar el pago. Verifique que el monto no supere el saldo pendiente o que no esté pagada.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido a pagar.");
        }
    }

    private void cargarTablaAlicuotas() {
        DefaultTableModel modelo = (DefaultTableModel) tblAlicuotas.getModel();
        modelo.setRowCount(0);
        List<Alicuota> lista;
        if (usuarioActual != null && usuarioActual.getRol() == Rol.RESIDENTE) {
            String depto = usuarioActual.getNumeroDepartamento();
            lista = (depto != null && !depto.isEmpty())
                    ? controlador.listarAlicuotasPorDepartamento(depto)
                    : Collections.emptyList();
        } else {
            lista = controlador.listarAlicuotas();
        }
        for (Alicuota a : lista) {
            String residente = controlador.obtenerNombreResidentePorDepto(a.getNumeroDepartamento());
            modelo.addRow(new Object[] {
                a.getIdAlicuota(),
                a.getNumeroDepartamento(),
                residente,
                a.getMesAnio(),
                a.getMontoBase(),
                a.getSaldoPendiente(),
                a.isPagada() ? "PAGADA" : "PENDIENTE"
            });
        }
    }

    public void refrescarDatos() {
        this.controlador = new ControladorPago();
        cargarComboDepartamentos();
        cargarTablaAlicuotas();
    }
}