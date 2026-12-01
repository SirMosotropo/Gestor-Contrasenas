package gui.paneles.boveda;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import gui.modelos.GestorContrasenaTableModel;

// Bóveda de contraseñas: buscador, tabla y acciones sobre la fila seleccionada
public class PanelBoveda extends JPanel {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	private JTextField txtBuscar;
	private JButton btnBuscar;
	private GestorContrasenaTableModel modeloTabla;
	private JTable tablaBoveda;
	private JButton btnCopiarUser;
	private JButton btnCopiarPass;
	private JButton btnVerPass;

	public PanelBoveda() {
		super(new BorderLayout(10, 10));
		setBorder(BorderFactory.createTitledBorder("Bóveda de Contraseñas"));

		// Barra superior de la bóveda (Buscador)
		JPanel panelAccionesBovedaTop = new JPanel(new BorderLayout(5, 0));
		txtBuscar = new JTextField(" Buscar en la bóveda...");
		btnBuscar = new JButton("Buscar");
		panelAccionesBovedaTop.add(txtBuscar, BorderLayout.CENTER);
		panelAccionesBovedaTop.add(btnBuscar, BorderLayout.EAST);
		add(panelAccionesBovedaTop, BorderLayout.NORTH);

		// Tabla con el modelo propio dentro de un JScrollPane
		modeloTabla = new GestorContrasenaTableModel();
		tablaBoveda = new JTable(modeloTabla);
		add(new JScrollPane(tablaBoveda), BorderLayout.CENTER);

		// Barra inferior de la bóveda (Acciones sobre la fila seleccionada)
		JPanel panelAccionesBovedaBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		btnCopiarUser = new JButton("📋 Copiar Usuario");
		btnCopiarPass = new JButton("🔑 Copiar Contraseña");
		btnVerPass = new JButton("👁 Mostrar Contraseña");
		panelAccionesBovedaBottom.add(btnCopiarUser);
		panelAccionesBovedaBottom.add(btnCopiarPass);
		panelAccionesBovedaBottom.add(btnVerPass);
		add(panelAccionesBovedaBottom, BorderLayout.SOUTH);
	}
}
