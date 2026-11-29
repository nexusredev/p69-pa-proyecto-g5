package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import model.Residente;
import controller.ControladorResidente;

import javax.swing.JOptionPane;

public class PnlResidentes extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField txtCedula;
    private JTextField txtNombres;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtDepartamento;
    private JTable tblResidentes;

    private ControladorResidente controlador;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                PnlResidentes frame = new PnlResidentes();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public PnlResidentes() {

        controlador = new ControladorResidente();

        setTitle("Gestión de Residentes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 850, 600);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(245, 247, 250));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("GESTIÓN DE RESIDENTES");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(35, 55, 80));
        lblTitulo.setBounds(250, 20, 350, 35);
        contentPane.add(lblTitulo);

        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setBounds(40, 67, 100, 25);
        contentPane.add(lblCedula);

        txtCedula = new JTextField();
        txtCedula.setBounds(160, 65, 220, 30);
        contentPane.add(txtCedula);

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setBounds(40, 102, 100, 25);
        contentPane.add(lblNombres);

        txtNombres = new JTextField();
        txtNombres.setBounds(160, 105, 220, 30);
        contentPane.add(txtNombres);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(40, 147, 100, 25);
        contentPane.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(160, 145, 220, 30);
        contentPane.add(txtTelefono);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(40, 182, 100, 25);
        contentPane.add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(160, 185, 220, 30);
        contentPane.add(txtCorreo);

        JLabel lblDepartamento = new JLabel("Departamento:");
        lblDepartamento.setBounds(40, 227, 110, 25);
        contentPane.add(lblDepartamento);

        txtDepartamento = new JTextField();
        txtDepartamento.setBounds(160, 225, 220, 30);
        contentPane.add(txtDepartamento);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 12));
        btnRegistrar.setBounds(40, 298, 110, 35);
        btnRegistrar.addActionListener(e -> registrarResidente());
        contentPane.add(btnRegistrar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setText("Actualizar");
        btnActualizar.setFont(new Font("Arial", Font.BOLD, 12));
        btnActualizar.setBounds(160, 298, 115, 35);
        btnActualizar.addActionListener(e -> actualizarResidente());
        contentPane.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setText("Eliminar");
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setBounds(285, 298, 115, 35);
        btnEliminar.addActionListener(e -> eliminarResidente());
        contentPane.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setFont(new Font("Arial", Font.BOLD, 12));
        btnLimpiar.setBounds(410, 298, 115, 35);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        contentPane.add(btnLimpiar);

        JLabel lblTabla = new JLabel("LISTA DE RESIDENTES");
        lblTabla.setFont(new Font("Arial", Font.BOLD, 16));
        lblTabla.setBounds(40, 356, 250, 25);
        contentPane.add(lblTabla);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(39, 391, 750, 150);
        contentPane.add(scrollPane);

        tblResidentes = new JTable();

        tblResidentes.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "Cédula",
                "Nombres",
                "Teléfono",
                "Correo",
                "Departamento"
            }
        ));

        tblResidentes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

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
        String departamento = txtDepartamento.getText().trim();

        if (cedula.isEmpty() || nombres.isEmpty() ||
                telefono.isEmpty() || correo.isEmpty() ||
                departamento.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Completa todos los campos.");
            return;
        }

        Residente residente = new Residente(
                cedula, nombres, telefono, correo, departamento);

        if (controlador.registrarResidente(residente)) {
            cargarResidentes();
            limpiarCampos();

            JOptionPane.showMessageDialog(this,
                    "Residente registrado correctamente.");
        }
    }

    private void actualizarResidente() {

        int fila = tblResidentes.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un residente de la tabla.");
            return;
        }

        String cedula = txtCedula.getText().trim();
        String nombres = txtNombres.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        String departamento = txtDepartamento.getText().trim();

        if (cedula.isEmpty() || nombres.isEmpty() ||
                telefono.isEmpty() || correo.isEmpty() ||
                departamento.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Completa todos los campos.");
            return;
        }

        Residente residente = new Residente(
                cedula, nombres, telefono, correo, departamento);

        if (controlador.actualizarResidente(fila, residente)) {
            cargarResidentes();
            limpiarCampos();

            JOptionPane.showMessageDialog(this,
                    "Residente actualizado correctamente.");
        }
    }

    private void eliminarResidente() {

        int fila = tblResidentes.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un residente de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Deseas eliminar este residente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            if (controlador.eliminarResidente(fila)) {
                cargarResidentes();
                limpiarCampos();

                JOptionPane.showMessageDialog(this,
                        "Residente eliminado correctamente.");
            }
        }
    }

    private void limpiarCampos() {

        txtCedula.setText("");
        txtNombres.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDepartamento.setText("");

        tblResidentes.clearSelection();
    }

    private void cargarDatosSeleccionados() {

        int fila = tblResidentes.getSelectedRow();

        if (fila != -1) {
            txtCedula.setText(tblResidentes.getValueAt(fila, 0).toString());
            txtNombres.setText(tblResidentes.getValueAt(fila, 1).toString());
            txtTelefono.setText(tblResidentes.getValueAt(fila, 2).toString());
            txtCorreo.setText(tblResidentes.getValueAt(fila, 3).toString());
            txtDepartamento.setText(tblResidentes.getValueAt(fila, 4).toString());
        }
    }

    private void cargarResidentes() {

        DefaultTableModel modelo =
                (DefaultTableModel) tblResidentes.getModel();

        modelo.setRowCount(0);

        for (Residente residente : controlador.listarResidentes()) {
            modelo.addRow(new Object[] {
                residente.getCedula(),
                residente.getNombres(),
                residente.getTelefono(),
                residente.getCorreo(),
                residente.getNumeroDepartamento()
            });
        }
    }
}