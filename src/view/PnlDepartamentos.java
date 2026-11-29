package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

import model.Departamento;
import controller.ControladorDepartamento;

public class PnlDepartamentos extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextField txtNumero;
    private JTextField txtTorre;
    private JTextField txtAlicuota;
    private JCheckBox chkOcupado;
    private JTable tblDepartamentos;

    private ControladorDepartamento controlador;

    public PnlDepartamentos() {

        controlador = new ControladorDepartamento();

        setLayout(null);

        JLabel lblTitulo = new JLabel("GESTIÓN DE DEPARTAMENTOS");
        lblTitulo.setBounds(220, 10, 250, 25);
        add(lblTitulo);

        JLabel lblNumero = new JLabel("Número:");
        lblNumero.setBounds(10, 55, 80, 25);
        add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(100, 55, 90, 25);
        add(txtNumero);

        JLabel lblTorre = new JLabel("Torre:");
        lblTorre.setBounds(10, 90, 80, 25);
        add(lblTorre);

        txtTorre = new JTextField();
        txtTorre.setBounds(100, 90, 90, 25);
        add(txtTorre);

        JLabel lblAlicuota = new JLabel("Alícuota base:");
        lblAlicuota.setBounds(10, 135, 90, 25);
        add(lblAlicuota);

        txtAlicuota = new JTextField();
        txtAlicuota.setBounds(100, 135, 90, 25);
        add(txtAlicuota);

        chkOcupado = new JCheckBox("Ocupado");
        chkOcupado.setBounds(10, 179, 100, 25);
        add(chkOcupado);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(139, 231, 110, 30);
        btnRegistrar.addActionListener(e -> registrarDepartamento());
        add(btnRegistrar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(259, 231, 110, 30);
        btnActualizar.addActionListener(e -> actualizarDepartamento());
        add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(379, 231, 100, 30);
        btnEliminar.addActionListener(e -> eliminarDepartamento());
        add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(489, 231, 100, 30);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        add(btnLimpiar);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(200, 59, 400, 145);
        add(scrollPane);

        tblDepartamentos = new JTable();

        tblDepartamentos.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "Número",
                "Torre",
                "Alícuota base",
                "Ocupado"
            }
        ));

        tblDepartamentos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        scrollPane.setViewportView(tblDepartamentos);

        tblDepartamentos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarDatosSeleccionados();
            }
        });

        cargarDepartamentos();
    }

    private void registrarDepartamento() {

        try {
            String numero = txtNumero.getText().trim();
            String torre = txtTorre.getText().trim();
            String textoAlicuota = txtAlicuota.getText().trim();

            if (numero.isEmpty() || torre.isEmpty() || textoAlicuota.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Completa todos los campos.");
                return;
            }

            double alicuota = Double.parseDouble(textoAlicuota);

            if (alicuota < 0) {
                JOptionPane.showMessageDialog(this,
                        "La alícuota no puede ser negativa.");
                return;
            }

            boolean ocupado = chkOcupado.isSelected();

            Departamento departamento =
                    new Departamento(numero, torre, alicuota, ocupado);

            if (controlador.registrarDepartamento(departamento)) {

                cargarDepartamentos();
                limpiarCampos();

                JOptionPane.showMessageDialog(this,
                        "Departamento registrado correctamente.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La alícuota debe ser un número válido.");
        }
    }

    private void actualizarDepartamento() {

        int fila = tblDepartamentos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un departamento de la tabla.");
            return;
        }

        try {
            String numero = txtNumero.getText().trim();
            String torre = txtTorre.getText().trim();
            String textoAlicuota = txtAlicuota.getText().trim();

            if (numero.isEmpty() || torre.isEmpty() || textoAlicuota.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Completa todos los campos.");
                return;
            }

            double alicuota = Double.parseDouble(textoAlicuota);

            if (alicuota < 0) {
                JOptionPane.showMessageDialog(this,
                        "La alícuota no puede ser negativa.");
                return;
            }

            Departamento departamento =
                    new Departamento(numero, torre, alicuota,
                            chkOcupado.isSelected());

            if (controlador.actualizarDepartamento(fila, departamento)) {

                cargarDepartamentos();
                limpiarCampos();

                JOptionPane.showMessageDialog(this,
                        "Departamento actualizado correctamente.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "La alícuota debe ser un número válido.");
        }
    }

    private void eliminarDepartamento() {

        int fila = tblDepartamentos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un departamento de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Deseas eliminar este departamento?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            if (controlador.eliminarDepartamento(fila)) {

                cargarDepartamentos();
                limpiarCampos();

                JOptionPane.showMessageDialog(this,
                        "Departamento eliminado correctamente.");
            }
        }
    }

    private void limpiarCampos() {

        txtNumero.setText("");
        txtTorre.setText("");
        txtAlicuota.setText("");
        chkOcupado.setSelected(false);

        tblDepartamentos.clearSelection();
    }

    private void cargarDatosSeleccionados() {

        int fila = tblDepartamentos.getSelectedRow();

        if (fila != -1) {

            txtNumero.setText(
                    tblDepartamentos.getValueAt(fila, 0).toString());

            txtTorre.setText(
                    tblDepartamentos.getValueAt(fila, 1).toString());

            txtAlicuota.setText(
                    tblDepartamentos.getValueAt(fila, 2).toString());

            chkOcupado.setSelected(
                    tblDepartamentos.getValueAt(fila, 3).toString().equals("Sí"));
        }
    }

    private void cargarDepartamentos() {

        DefaultTableModel modelo =
                (DefaultTableModel) tblDepartamentos.getModel();

        modelo.setRowCount(0);

        for (Departamento departamento : controlador.listarDepartamentos()) {

            modelo.addRow(new Object[] {
                departamento.getNumero(),
                departamento.getTorre(),
                departamento.getAlicuotaBase(),
                departamento.isOcupado() ? "Sí" : "No"
            });
        }
    }
}