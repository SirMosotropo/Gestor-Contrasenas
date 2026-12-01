package gui.paneles.generador;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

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
	}
}
