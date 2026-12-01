package gui;

import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;

// Ventana de inicio de sesión: es lo primero que ve el usuario al abrir la aplicación
public class VentanaLogin extends JFrame {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	private JPasswordField txtMasterPass;
	private JButton btnDesbloquear;

	public VentanaLogin() {

		// Métodos configurables fundamentales de la ventana
		setTitle("Javault - Inicio de Sesión");
		setSize(420, 250);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);

		// Panel con GridBagLayout para centrar la caja de login
		JPanel panelLogin = new JPanel(new GridBagLayout());
		JPanel cajaLogin = new JPanel(new GridLayout(3, 1, 10, 10));
		cajaLogin.setBorder(BorderFactory.createTitledBorder("Inicio de Sesión"));

		cajaLogin.add(new JLabel("Introduce tu Contraseña Maestra:"));
		txtMasterPass = new JPasswordField(20);
		cajaLogin.add(txtMasterPass);
		btnDesbloquear = new JButton("Desbloquear");
		cajaLogin.add(btnDesbloquear);

		panelLogin.add(cajaLogin);
		add(panelLogin);

		getRootPane().setDefaultButton(btnDesbloquear); // Entrar con tecla Enter

		// Evento para desbloquear: abre la ventana principal y cierra el login
		btnDesbloquear.addActionListener(e -> desbloquear());
	}

	private void desbloquear() {
		// TODO: validar la contraseña maestra (txtMasterPass.getPassword()) antes de entrar
		VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
		ventanaPrincipal.setVisible(true);
		dispose(); // Cerramos la ventana de login
	}
}