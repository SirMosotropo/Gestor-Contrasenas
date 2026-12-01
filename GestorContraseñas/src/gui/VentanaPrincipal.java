package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import gui.paneles.boveda.PanelBoveda;
import gui.paneles.generador.PanelAjusteSeguridad;
import gui.paneles.generador.PanelGenerador;

// Ventana principal de la aplicación (se abre tras desbloquear en VentanaLogin).
// Solo se encarga de la estructura: menú, cabecera y navegación entre paneles.
// El contenido de cada apartado vive en su propia clase dentro de gui.paneles.
public class VentanaPrincipal extends JFrame {
	// Declaramos serialVersionUID para evitar el aviso de interfaz Serializable
	private static final long serialVersionUID = 1L;

	// Nombres de las "tarjetas" del CardLayout
	private static final String VISTA_GENERADOR = "MENU_GENERADOR";
	private static final String VISTA_BOVEDA = "MENU_BOVEDA";

	private CardLayout cardLayout;
	private JPanel panelCenterContainer;
	private PanelAjusteSeguridad panelBottom;

	public VentanaPrincipal() {

		// Métodos configurables fundamentales de la ventana
		setTitle("Javault - Gestor de Contraseñas");
		setSize(850, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		setJMenuBar(crearMenu()); // IMPORTANTE: sin esto no aparece el menú horizontal superior
		add(crearPanelSuperior(), BorderLayout.NORTH);

		// Contenedor central con CardLayout para cambiar entre apartados
		cardLayout = new CardLayout();
		panelCenterContainer = new JPanel(cardLayout);
		panelCenterContainer.add(new PanelGenerador(), VISTA_GENERADOR);
		panelCenterContainer.add(new PanelBoveda(), VISTA_BOVEDA);
		add(panelCenterContainer, BorderLayout.CENTER);

		// Panel inferior de ajuste de seguridad global
		panelBottom = new PanelAjusteSeguridad();
		add(panelBottom, BorderLayout.SOUTH);

		// Vista inicial al entrar
		activarVistaGenerador();
	}

	// Menú superior horizontal con opciones desplegables en cada objeto
	private JMenuBar crearMenu() {
		JMenuBar menuBar = new JMenuBar();

		JMenu menuArchivo = new JMenu("Archivo");
		JMenuItem itemSalir = new JMenuItem("Salir");
		itemSalir.addActionListener(e -> System.exit(0));
		menuArchivo.add(itemSalir);

		JMenu menuNavegacion = new JMenu("Navegación");
		JMenuItem itemBoveda = new JMenuItem("Ver Bóveda");
		JMenuItem itemGenerador = new JMenuItem("Generador");
		itemBoveda.addActionListener(e -> activarVistaBoveda());
		itemGenerador.addActionListener(e -> activarVistaGenerador());
		menuNavegacion.add(itemBoveda);
		menuNavegacion.add(itemGenerador);

		menuBar.add(menuArchivo);
		menuBar.add(menuNavegacion);
		return menuBar;
	}

	// Panel superior integrado en la zona NORTH de la ventana
	private JPanel crearPanelSuperior() {
		JLabel titulo = new JLabel("Javault");
		titulo.setFont(new Font("Calibri", Font.ITALIC, 40));

		JPanel panelTop = new JPanel(new BorderLayout());
		panelTop.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		panelTop.add(titulo, BorderLayout.WEST);

		JPanel panelMenuButtons = new JPanel();
		JButton btnVerBoveda = new JButton("Ver Bóveda / Usuarios");
		JButton btnGenerador = new JButton("Generador");
		btnVerBoveda.addActionListener(e -> activarVistaBoveda());
		btnGenerador.addActionListener(e -> activarVistaGenerador());
		panelMenuButtons.add(btnVerBoveda);
		panelMenuButtons.add(btnGenerador);
		panelTop.add(panelMenuButtons, BorderLayout.EAST);

		return panelTop;
	}

	private void activarVistaGenerador() {
		cardLayout.show(panelCenterContainer, VISTA_GENERADOR);
		panelBottom.setVisible(true);
	}

	private void activarVistaBoveda() {
		cardLayout.show(panelCenterContainer, VISTA_BOVEDA);
		panelBottom.setVisible(false);
	}
}
