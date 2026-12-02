package gui.paneles.generador;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import bd.GestorBD;
import domain.Contrasena;
import domain.SeguridadContrasena;

// Formulario de generación y creación de contraseñas
public class PanelGenerador extends JPanel {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	private JTextField txtSitio;
	private JTextField txtUsuario;
	private JSpinner spinnerLongitud;
	private JCheckBox chkMayus;
	private JCheckBox chkNumeros;
	private JCheckBox chkSimbolos;
	private JPasswordField txtPasswordGenerada;
	private JProgressBar barraSeguridad;
	private JButton btnGuardarContrasena;

	public PanelGenerador() {
		super(new BorderLayout(10, 10));
		setBorder(BorderFactory.createTitledBorder("Crear Nueva Contraseña"));

		// Disposición en rejilla uniforme con GridLayout
		JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));

		panelFormulario.add(new JLabel("Sitio Web / Servicio:"));
		txtSitio = new JTextField("https://ejemplo.com");
		panelFormulario.add(txtSitio);

		panelFormulario.add(new JLabel("Usuario / Email:"));
		txtUsuario = new JTextField("usuario@ejemplo.com");
		panelFormulario.add(txtUsuario);

		panelFormulario.add(new JLabel("Longitud de Contraseña:"));
		// Control JSpinner utilizando SpinnerNumberModel
		spinnerLongitud = new JSpinner(new SpinnerNumberModel(12, 6, 32, 1));
		panelFormulario.add(spinnerLongitud);

		panelFormulario.add(new JLabel("Opciones de Caracteres:"));
		// Controles de opción múltiple JCheckBox
		JPanel panelCheckboxes = new JPanel();
		chkMayus = new JCheckBox("Mayúsculas", true);
		chkNumeros = new JCheckBox("Números", true);
		chkSimbolos = new JCheckBox("Símbolos", true);
		panelCheckboxes.add(chkMayus);
		panelCheckboxes.add(chkNumeros);
		panelCheckboxes.add(chkSimbolos);
		panelFormulario.add(panelCheckboxes);

		panelFormulario.add(new JLabel("Contraseña Generada:"));
		// Campo de texto con ocultación de contraseña JPasswordField
		txtPasswordGenerada = new JPasswordField("P@ssw0rd2026!");
		panelFormulario.add(txtPasswordGenerada);

		panelFormulario.add(new JLabel("Nivel de Seguridad:"));
		// Barra de progreso JProgressBar
		barraSeguridad = new JProgressBar(0, 100);
		barraSeguridad.setValue(85);
		barraSeguridad.setStringPainted(true);
		panelFormulario.add(barraSeguridad);

		add(panelFormulario, BorderLayout.CENTER);

		JPanel panelBotonGenerar = new JPanel();
		btnGuardarContrasena = new JButton("Guardar en Bóveda");
		panelBotonGenerar.add(btnGuardarContrasena);
		add(panelBotonGenerar, BorderLayout.SOUTH);

		btnGuardarContrasena.addActionListener(e -> guardarEnBoveda());
	}

	// Recoge los datos del formulario y los guarda en la base de datos
	private void guardarEnBoveda() {
		String servicio = txtSitio.getText().trim();
		String usuario = txtUsuario.getText().trim();
		String password = new String(txtPasswordGenerada.getPassword()); // JPasswordField devuelve char[]

		// 1) Comprobamos que no falte nada (en la BD son NOT NULL)
		if (servicio.isEmpty() || usuario.isEmpty() || password.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Rellena el servicio, el usuario y la contraseña.",
					"Faltan datos", JOptionPane.WARNING_MESSAGE);
			return;
		}

		// 2) Creamos el objeto (sin id: se lo pondrá la BD) y lo guardamos
		Contrasena nueva = new Contrasena(servicio, usuario, password, calcularSeguridad());

		if (GestorBD.insertarContrasena(nueva)) {
			JOptionPane.showMessageDialog(this, "Contraseña guardada en la bóveda.");
		} else {
			// El fallo más habitual es la restricción UNIQUE(servicio, usuario)
			JOptionPane.showMessageDialog(this,
					"No se ha podido guardar.\n¿Ya existe una contraseña para ese servicio y usuario?",
					"Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	// Traduce el valor de la barra (0-100) a DEBIL / MEDIA / FUERTE
	private SeguridadContrasena calcularSeguridad() {
		int valor = barraSeguridad.getValue();
		if (valor < 40) return SeguridadContrasena.DEBIL;
		if (valor < 70) return SeguridadContrasena.MEDIA;
		return SeguridadContrasena.FUERTE;
	}
}
