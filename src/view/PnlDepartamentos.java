package view;

import controller.ControladorDepartamento;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.Departamento;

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

        setBackground(EstilosUI.FONDO_GENERAL);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Gestión de Departamentos");
        lblTitulo.setFont(EstilosUI.bold(18f));
        lblTitulo.setForeground(EstilosUI.AZUL_OSCURO);
        lblTitulo.setBounds(20, 12, 320, 28);
        add(lblTitulo);

        JLabel lblNumero = new JLabel("Número:");
        lblNumero.setFont(EstilosUI.bold(12f));
        lblNumero.setBounds(20, 55, 95, 25);
        add(lblNumero);

        txtNumero = new JTextField();
        txtNumero.setBounds(120, 55, 110, 26);
        add(txtNumero);

        JLabel lblTorre = new JLabel("Torre:");
        lblTorre.setFont(EstilosUI.bold(12f));
        lblTorre.setBounds(20, 92, 95, 25);
        add(lblTorre);

        txtTorre = new JTextField();
        txtTorre.setBounds(120, 92, 110, 26);
        add(txtTorre);

        JLabel lblAlicuota = new JLabel("Alícuota base:");
        lblAlicuota.setFont(EstilosUI.bold(12f));
        lblAlicuota.setBounds(20, 129, 95, 25);
        add(lblAlicuota);

        txtAlicuota = new JTextField();
        txtAlicuota.setBounds(120, 129, 110, 26);
        add(txtAlicuota);

        chkOcupado = new JCheckBox("Ocupado");
        chkOcupado.setFont(EstilosUI.bold(12f));
        chkOcupado.setOpaque(false);
        chkOcupado.setBounds(20, 168, 110, 25);
        add(chkOcupado);

        JButton btnRegistrar = new JButton("Guardar");
        btnRegistrar.setBounds(140, 225, 110, 32);
        EstilosUI.estilizarBoton(btnRegistrar, EstilosUI.AZUL_GUARDAR);
        btnRegistrar.addActionListener(e -> registrarDepartamento());
        add(btnRegistrar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(260, 225, 110, 32);
        EstilosUI.estilizarBoton(btnActualizar, EstilosUI.VERDE_ACTUALIZAR);
        btnActualizar.addActionListener(e -> actualizarDepartamento());
        add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(380, 225, 105, 32);
        EstilosUI.estilizarBoton(btnEliminar, EstilosUI.ROJO_ELIMINAR);
        btnEliminar.addActionListener(e -> eliminarDepartamento());
        add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(495, 225, 105, 32);
        EstilosUI.estilizarBoton(btnLimpiar, EstilosUI.GRIS_LIMPIAR);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        add(btnLimpiar);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(250, 55, 410, 150);
        add(scrollPane);

        DefaultTableModel modeloNoEditable = new DefaultTableModel(
            new Object[][] {},
            new String[] { "Número", "Torre", "Alícuota base", "Estado" }
        ) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblDepartamentos = new JTable(modeloNoEditable);
        tblDepartamentos.setRowHeight(24);
        tblDepartamentos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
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
                JOptionPane.showMessageDialog(this, "Completa todos los campos.");
                return;
            }

            double alicuota = Double.parseDouble(textoAlicuota);

            if (alicuota < 0) {
                JOptionPane.showMessageDialog(this, "La alícuota no puede ser negativa.");
                return;
            }

            boolean ocupado = chkOcupado.isSelected();
            Departamento departamento = new Departamento(numero, torre, alicuota, ocupado);

            if (controlador.registrarDepartamento(departamento)) {
                cargarDepartamentos();
                limpiarCampos();
                JOptionPane.showMessageDialog(this, "Departamento registrado correctamente.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La alícuota debe ser un número válido.");
        }
    }

    private void actualizarDepartamento() {
        int fila = tblDepartamentos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un departamento de la tabla.");
            return;
        }

        try {
            String numero = txtNumero.getText().trim();
            String torre = txtTorre.getText().trim();
            String textoAlicuota = txtAlicuota.getText().trim();

            if (numero.isEmpty() || torre.isEmpty() || textoAlicuota.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos.");
                return;
            }

            double alicuota = Double.parseDouble(textoAlicuota);

            if (alicuota < 0) {
                JOptionPane.showMessageDialog(this, "La alícuota no puede ser negativa.");
                return;
            }

            Departamento departamento = new Departamento(numero, torre, alicuota, chkOcupado.isSelected());

            if (controlador.actualizarDepartamento(fila, departamento)) {
                cargarDepartamentos();
                limpiarCampos();
                JOptionPane.showMessageDialog(this, "Departamento actualizado correctamente.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La alícuota debe ser un número válido.");
        }
    }

    private void eliminarDepartamento() {
        int fila = tblDepartamentos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un departamento de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas eliminar este departamento?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION && controlador.eliminarDepartamento(fila)) {
            cargarDepartamentos();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Departamento eliminado correctamente.");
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
            txtNumero.setText(tblDepartamentos.getValueAt(fila, 0).toString());
            txtTorre.setText(tblDepartamentos.getValueAt(fila, 1).toString());
            txtAlicuota.setText(tblDepartamentos.getValueAt(fila, 2).toString());
            chkOcupado.setSelected(tblDepartamentos.getValueAt(fila, 3).toString().equals("Ocupado"));
        }
    }

    private void cargarDepartamentos() {
        DefaultTableModel modelo = (DefaultTableModel) tblDepartamentos.getModel();
        modelo.setRowCount(0);

        for (Departamento departamento : controlador.listarDepartamentos()) {
            modelo.addRow(new Object[] {
                departamento.getNumero(),
                departamento.getTorre(),
                departamento.getAlicuotaBase(),
                departamento.isOcupado() ? "Ocupado" : "Disponible"
            });
        }
    }

    public void refrescarDatos() {
        cargarDepartamentos();
    }
}