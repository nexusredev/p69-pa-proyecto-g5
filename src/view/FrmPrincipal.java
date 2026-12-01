package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import model.Rol;
import model.Usuario;

public class FrmPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Usuario usuarioActual;
    private JPanel pnlContenido;
    private CardLayout cardLayout;

    private JButton btnDepartamentos;
    private JButton btnResidentes;
    private JButton btnAlicuotas;

    private PnlDepartamentos pnlDepartamentos;
    private PnlResidentes pnlResidentes;
    private PnlAlicuotasPagos pnlAlicuotas;

    public FrmPrincipal(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;

        setTitle("CONDOADMIN - Conjunto Residencial Vista Verde");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 650);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(EstilosUI.FONDO_GENERAL);
        setContentPane(contentPane);

        // 1. Barra superior (NORTH)
        JPanel pnlSuperior = new JPanel(new BorderLayout());
        pnlSuperior.setBackground(EstilosUI.AZUL_OSCURO);
        pnlSuperior.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblSistema = new JLabel("CONDOADMIN  |  Vista Verde");
        lblSistema.setFont(EstilosUI.bold(16f));
        lblSistema.setForeground(Color.WHITE);
        pnlSuperior.add(lblSistema, BorderLayout.WEST);

        JPanel pnlUsuario = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        pnlUsuario.setOpaque(false);

        String infoUsuario = (usuarioActual != null)
                ? "Usuario: " + usuarioActual.getUsername() + " (" + usuarioActual.getRol() + ")"
                : "Vista previa de diseño";
        JLabel lblUsuario = new JLabel(infoUsuario);
        lblUsuario.setFont(EstilosUI.regular(13f));
        lblUsuario.setForeground(Color.WHITE);

        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        EstilosUI.estilizarBoton(btnCerrarSesion, EstilosUI.ROJO_ELIMINAR);
        btnCerrarSesion.setPreferredSize(new Dimension(130, 30));
        btnCerrarSesion.addActionListener(e -> {
            new FrmLogin().setVisible(true);
            dispose();
        });

        pnlUsuario.add(lblUsuario);
        pnlUsuario.add(btnCerrarSesion);
        pnlSuperior.add(pnlUsuario, BorderLayout.EAST);
        contentPane.add(pnlSuperior, BorderLayout.NORTH);

        // 2. Menú lateral izquierdo (WEST)
        JPanel pnlLateral = new JPanel(new BorderLayout());
        pnlLateral.setBackground(new Color(235, 240, 246));
        pnlLateral.setPreferredSize(new Dimension(215, 0));
        pnlLateral.setBorder(new EmptyBorder(20, 15, 20, 15));

        JPanel pnlMenuBotones = new JPanel(new GridLayout(3, 1, 0, 12));
        pnlMenuBotones.setOpaque(false);

        btnDepartamentos = new JButton("Departamentos");
        btnResidentes = new JButton("Residentes");
        btnAlicuotas = new JButton("Alícuotas y Pagos");

        EstilosUI.estilizarBoton(btnDepartamentos, EstilosUI.AZUL_GUARDAR);
        EstilosUI.estilizarBoton(btnResidentes, EstilosUI.AZUL_GUARDAR);
        EstilosUI.estilizarBoton(btnAlicuotas, EstilosUI.AZUL_GUARDAR);

        btnDepartamentos.setPreferredSize(new Dimension(185, 42));
        btnResidentes.setPreferredSize(new Dimension(185, 42));
        btnAlicuotas.setPreferredSize(new Dimension(185, 42));

        pnlMenuBotones.add(btnDepartamentos);
        pnlMenuBotones.add(btnResidentes);
        pnlMenuBotones.add(btnAlicuotas);
        pnlLateral.add(pnlMenuBotones, BorderLayout.NORTH);
        contentPane.add(pnlLateral, BorderLayout.WEST);

        cardLayout = new CardLayout();
        pnlContenido = new JPanel(cardLayout);
        pnlContenido.setBackground(EstilosUI.FONDO_GENERAL);

        pnlDepartamentos = new PnlDepartamentos();
        pnlResidentes = new PnlResidentes();
        pnlAlicuotas = new PnlAlicuotasPagos(usuarioActual);

        pnlContenido.add(pnlDepartamentos, "DEPARTAMENTOS");
        pnlContenido.add(pnlResidentes, "RESIDENTES");
        pnlContenido.add(pnlAlicuotas, "ALICUOTAS");
        contentPane.add(pnlContenido, BorderLayout.CENTER);

        btnDepartamentos.addActionListener(e -> {
            pnlDepartamentos.refrescarDatos();
            cardLayout.show(pnlContenido, "DEPARTAMENTOS");
        });
        btnResidentes.addActionListener(e -> {
            pnlResidentes.refrescarDatos();
            cardLayout.show(pnlContenido, "RESIDENTES");
        });
        btnAlicuotas.addActionListener(e -> {
            pnlAlicuotas.refrescarDatos();
            cardLayout.show(pnlContenido, "ALICUOTAS");
        });

        configurarPermisosPorRol();
    }

    private void configurarPermisosPorRol() {
        if (usuarioActual == null) {
            cardLayout.show(pnlContenido, "DEPARTAMENTOS");
            return;
        }

        if (usuarioActual.getRol() == Rol.RESIDENTE) {
            btnDepartamentos.setVisible(false);
            btnResidentes.setVisible(false);
            pnlAlicuotas.refrescarDatos();
            cardLayout.show(pnlContenido, "ALICUOTAS");
        } else if (usuarioActual.getRol() == Rol.GUARDIANIA) {
            btnDepartamentos.setVisible(false);
            btnAlicuotas.setVisible(false);
            pnlResidentes.refrescarDatos();
            cardLayout.show(pnlContenido, "RESIDENTES");
        } else {
            pnlDepartamentos.refrescarDatos();
            cardLayout.show(pnlContenido, "DEPARTAMENTOS");
        }
    }
}