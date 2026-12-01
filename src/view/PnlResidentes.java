package view;

import controller.ControladorDepartamento;
import controller.ControladorResidente;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.Departamento;
import model.Residente;

public class PnlResidentes extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextField txtCedula;
    private JTextField txtNombres;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JComboBox<String> cmbDepartamento;
    private JTable tblResidentes;

    private ControladorResidente controlador;

    public PnlResidentes() {
        controlador = new ControladorResidente();

        setBackground(EstilosUI.FONDO_GENERAL);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Gestión de Residentes");
        lblTitulo.setFont(EstilosUI.bold(18f));
        lblTitulo.setForeground(EstilosUI.AZUL_OSCURO);
        lblTitulo.setBounds(25, 15, 350, 28);
        add(lblTitulo);

        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setFont(EstilosUI.bold(12f));
        lblCedula.setBounds(25, 58, 110, 25);
        add(lblCedula);

        txtCedula = new JTextField();
        txtCedula.setBounds(145, 56, 220, 28);
        add(txtCedula);

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setFont(EstilosUI.bold(12f));
        lblNombres.setBounds(25, 96, 110, 25);
        add(lblNombres);

        txtNombres = new JTextField();
        txtNombres.setBounds(145, 94, 220, 28);
        add(txtNombres);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(EstilosUI.bold(12f));
        lblTelefono.setBounds(25, 134, 110, 25);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(145, 132, 220, 28);
        add(txtTelefono);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setFont(EstilosUI.bold(12f));
        lblCorreo.setBounds(25, 172, 110, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(145, 170, 220, 28);
        add(txtCorreo);

        JLabel lblDepartamento = new JLabel("Departamento:");
        lblDepartamento.setFont(EstilosUI.bold(12f));
        lblDepartamento.setBounds(25, 210, 110, 25);
        add(lblDepartamento);

        cmbDepartamento = new JComboBox<>();
        cmbDepartamento.setBounds(145, 208, 220, 28);
        add(cmbDepartamento);
        cargarComboDepartamentos();

        JButton btnRegistrar = new JButton("Guardar");
        btnRegistrar.setBounds(410, 56, 130, 32);
        EstilosUI.estilizarBoton(btnRegistrar, EstilosUI.AZUL_GUARDAR);
        btnRegistrar.addActionListener(e -> registrarResidente());
        add(btnRegistrar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(410, 98, 130, 32);
        EstilosUI.estilizarBoton(btnActualizar, EstilosUI.VERDE_ACTUALIZAR);
        btnActualizar.addActionListener(e -> actualizarResidente());
        add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(410, 140, 130, 32);
        EstilosUI.estilizarBoton(btnEliminar, EstilosUI.ROJO_ELIMINAR);
        btnEliminar.addActionListener(e -> eliminarResidente());
        add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(410, 182, 130, 32);
        EstilosUI.estilizarBoton(btnLimpiar, EstilosUI.GRIS_LIMPIAR);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        add(btnLimpiar);

        JLabel lblTabla = new JLabel("Residentes Registrados");
        lblTabla.setFont(EstilosUI.bold(14f));
        lblTabla.setBounds(25, 260, 250, 25);
        add(lblTabla);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(25, 290, 720, 220);
        add(scrollPane);

        DefaultTableModel modeloNoEditable = new DefaultTableModel(
            new Object[][] {},
            new String[] { "Cédula", "Nombres", "Teléfono", "Correo", "Departamento" }
        ) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblResidentes = new JTable(modeloNoEditable);
        tblResidentes.setRowHeight(24);
        tblResidentes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scrollPane.setViewportView(tblResidentes);

        tblResidentes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarDatosSeleccionados();
            }
        });

        cargarResidentes();
    }

    private void registrarResidente() {
        String cedula = txtCedula.getText().trim();
        String nombres = txtNombres.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String departamento = (cmbDepartamento.getSelectedItem() != null)
                ? cmbDepartamento.getSelectedItem().toString() : "";

        if (cedula.isEmpty() || nombres.isEmpty() || telefono.isEmpty()
                || correo.isEmpty() || departamento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.");
            return;
        }

        Residente residente = new Residente(cedula, nombres, telefono, correo, departamento);
        if (controlador.registrarResidente(residente)) {
            cargarResidentes();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Residente registrado correctamente.");
        }
    }

    private void actualizarResidente() {
        int fila = tblResidentes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un residente de la tabla.");
            return;
        }

        String cedula = txtCedula.getText().trim();
        String nombres = txtNombres.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String departamento = (cmbDepartamento.getSelectedItem() != null)
                ? cmbDepartamento.getSelectedItem().toString() : "";

        if (cedula.isEmpty() || nombres.isEmpty() || telefono.isEmpty()
                || correo.isEmpty() || departamento.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa todos los campos.");
            return;
        }

        Residente residente = new Residente(cedula, nombres, telefono, correo, departamento);
        if (controlador.actualizarResidente(fila, residente)) {
            cargarResidentes();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Residente actualizado correctamente.");
        }
    }

    private void eliminarResidente() {
        int fila = tblResidentes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un residente de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Deseas eliminar este residente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION && controlador.eliminarResidente(fila)) {
            cargarResidentes();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Residente eliminado correctamente.");
        }
    }

    private void limpiarCampos() {
        txtCedula.setText("");
        txtNombres.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        if (cmbDepartamento.getItemCount() > 0) {
            cmbDepartamento.setSelectedIndex(0);
        }
        tblResidentes.clearSelection();
    }

    private void cargarDatosSeleccionados() {
        int fila = tblResidentes.getSelectedRow();
        if (fila != -1) {
            txtCedula.setText(tblResidentes.getValueAt(fila, 0).toString());
            txtNombres.setText(tblResidentes.getValueAt(fila, 1).toString());
            txtTelefono.setText(tblResidentes.getValueAt(fila, 2).toString());
            txtCorreo.setText(tblResidentes.getValueAt(fila, 3).toString());
            cmbDepartamento.setSelectedItem(tblResidentes.getValueAt(fila, 4).toString());
        }
    }

    private void cargarResidentes() {
        DefaultTableModel modelo = (DefaultTableModel) tblResidentes.getModel();
        modelo.setRowCount(0);
        for (Residente r : controlador.listarResidentes()) {
            modelo.addRow(new Object[] {
                r.getCedula(),
                r.getNombres(),
                r.getTelefono(),
                r.getCorreo(),
                r.getNumeroDepartamento()
            });
        }
    }

    private void cargarComboDepartamentos() {
        cmbDepartamento.removeAllItems();
        ControladorDepartamento ctrlDepto = new ControladorDepartamento();
        for (Departamento d : ctrlDepto.listarDepartamentos()) {
            cmbDepartamento.addItem(d.getNumero());
        }
    }

    public void refrescarDatos() {
        cargarComboDepartamentos();
        cargarResidentes();
    }
}