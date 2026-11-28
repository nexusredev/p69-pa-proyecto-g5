package view;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import model.Usuario;

public class FrmPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private final Usuario usuarioActual;

	/**
	 * Create the frame.
	 */
	public FrmPrincipal(Usuario usuarioActual) {
		this.usuarioActual = usuarioActual;

		setTitle("CONDOADMIN - Conjunto Residencial Vista Verde");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1000, 650);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(EstilosUI.FONDO_GENERAL);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		configurarPermisosPorRol();
	}

	private void configurarPermisosPorRol() {
		String info = (usuarioActual != null)
			? "Bienvenido, " + usuarioActual.getUsername() + " | Rol: " + usuarioActual.getRol()
			: "Vista previa de diseño";

		JLabel lblBienvenida = new JLabel(info, SwingConstants.CENTER);
		lblBienvenida.setFont(EstilosUI.bold(16f));
		contentPane.add(lblBienvenida, BorderLayout.CENTER);
	}
}
