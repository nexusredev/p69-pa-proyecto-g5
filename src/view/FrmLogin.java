package view;

import controller.ControladorLogin;
import java.awt.Color;
import java.beans.Beans;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import model.Usuario;

public class FrmLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField txtPassword;
	private JButton btnIngresar;
	private ControladorLogin controladorLogin;

	/**
	 * Create the frame.
	 */
	public FrmLogin() {
		if (!Beans.isDesignTime()) {
			this.controladorLogin = new ControladorLogin();
		}

		setTitle("Login - CONDOADMIN");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 520, 380);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		JLabel lblIcono = new JLabel("");
		lblIcono.setIcon(EstilosUI.crearIconoEdificio());
		lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
		lblIcono.setBounds(210, 20, 100, 50);
		contentPane.add(lblIcono);

		JLabel lblTitulo = new JLabel("CONDOADMIN");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setForeground(new Color(30, 41, 59));
		lblTitulo.setFont(EstilosUI.bold(19f));
		lblTitulo.setBounds(40, 75, 440, 26);
		contentPane.add(lblTitulo);

		JLabel lblSubtitulo = new JLabel("Conjunto Residencial Vista Verde");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setForeground(new Color(30, 41, 59));
		lblSubtitulo.setFont(EstilosUI.bold(18f));
		lblSubtitulo.setBounds(40, 102, 440, 26);
		contentPane.add(lblSubtitulo);

		JLabel lblUsuario = new JLabel("Usuario");
		lblUsuario.setFont(EstilosUI.bold(12f));
		lblUsuario.setBounds(130, 145, 260, 20);
		contentPane.add(lblUsuario);

		txtUsuario = new JTextField();
		txtUsuario.setFont(EstilosUI.regular(13f));
		txtUsuario.setBounds(130, 167, 260, 30);
		contentPane.add(txtUsuario);

		JLabel lblPassword = new JLabel("Contraseña");
		lblPassword.setFont(EstilosUI.bold(12f));
		lblPassword.setBounds(130, 207, 260, 20);
		contentPane.add(lblPassword);

		txtPassword = new JPasswordField();
		txtPassword.setFont(EstilosUI.regular(13f));
		txtPassword.setBounds(130, 229, 260, 30);
		contentPane.add(txtPassword);

		btnIngresar = new JButton("Ingresar");
		btnIngresar.setBounds(130, 278, 260, 36);
		EstilosUI.estilizarBoton(btnIngresar, EstilosUI.AZUL_OSCURO);
		contentPane.add(btnIngresar);

		btnIngresar.addActionListener(e -> iniciarSesion());
		getRootPane().setDefaultButton(btnIngresar);
	}

	private void iniciarSesion() {
		String user = txtUsuario.getText();
		String pass = new String(txtPassword.getPassword());

		Usuario usuarioAutenticado = controladorLogin.autenticar(user, pass);
		if (usuarioAutenticado != null) {
			FrmPrincipal principal = new FrmPrincipal(usuarioAutenticado);
			principal.setVisible(true);
			dispose();
		} else {
			JOptionPane.showMessageDialog(
				this,
				"Credenciales incorrectas.",
				"Acceso denegado",
				JOptionPane.ERROR_MESSAGE
			);
			txtPassword.setText("");
			txtPassword.requestFocus();
		}
	}
}