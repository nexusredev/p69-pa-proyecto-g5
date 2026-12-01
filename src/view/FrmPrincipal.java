package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import model.Usuario;

public class FrmPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private final Usuario usuarioActual;

    public FrmPrincipal(Usuario usuarioActual) {

        this.usuarioActual = usuarioActual;

        setTitle("CONDOADMIN - Conjunto Residencial Vista Verde");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1000, 650);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(EstilosUI.FONDO_GENERAL);
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        contentPane.setLayout(new BorderLayout(0, 20));
        setContentPane(contentPane);

        configurarPermisosPorRol();
    }

    private void configurarPermisosPorRol() {

        String info = (usuarioActual != null)
                ? "Bienvenido, " + usuarioActual.getUsername()
                        + " | Rol: " + usuarioActual.getRol()
                : "Vista previa de diseño";

        JLabel lblBienvenida = new JLabel(info, SwingConstants.CENTER);
        lblBienvenida.setFont(EstilosUI.bold(18f));
        contentPane.add(lblBienvenida, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 80));
        panelBotones.setOpaque(false);

        JButton btnDepartamentos = new JButton("Gestión de Departamentos");
        JButton btnResidentes = new JButton("Gestión de Residentes");
        JButton btnAlicuotas = new JButton("Alícuotas y Pagos");

        btnDepartamentos.setFont(EstilosUI.bold(14f));
        btnResidentes.setFont(EstilosUI.bold(14f));
        btnAlicuotas.setFont(EstilosUI.bold(14f));

        btnDepartamentos.setPreferredSize(new java.awt.Dimension(250, 60));
        btnResidentes.setPreferredSize(new java.awt.Dimension(250, 60));
        btnAlicuotas.setPreferredSize(new java.awt.Dimension(250, 60));

        //acceso segun los roles
        if (usuarioActual != null) {
            if (usuarioActual.getRol() == model.Rol.RESIDENTE) {
                btnDepartamentos.setVisible(false);
                btnResidentes.setVisible(false);
            } else if (usuarioActual.getRol() == model.Rol.GUARDIANIA) {
                btnDepartamentos.setVisible(false);
                btnAlicuotas.setVisible(false);
            }
        }
        
        // Abrir ventana de Departamentos
        btnDepartamentos.addActionListener(e -> {

            JFrame ventana = new JFrame("Gestión de Departamentos");

            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setContentPane(new PnlDepartamentos());
            ventana.setSize(700, 400);
            ventana.setLocationRelativeTo(this);
            ventana.setVisible(true);
        });
        
        // Abrir ventana de Residentes
        btnResidentes.addActionListener(e -> {

            PnlResidentes ventana = new PnlResidentes();
            ventana.setVisible(true);
        });
        
        //panel de alicuotas
        btnAlicuotas.addActionListener(e -> {
            JFrame ventana = new JFrame("Gestión de Alícuotas y Pagos");
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setContentPane(new PnlAlicuotasPagos(usuarioActual));
            ventana.setSize(770, 490);
            ventana.setLocationRelativeTo(this);
            ventana.setVisible(true);
        });

        panelBotones.add(btnDepartamentos);
        panelBotones.add(btnResidentes);
        panelBotones.add(btnAlicuotas);

        contentPane.add(panelBotones, BorderLayout.CENTER);
    }
}