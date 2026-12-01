package domain;

public class Contrasena {
	private int id;                          // Identificador único (lo pone la BD sola)
	private String servicio;                 // Ej: gmail.com
	private String usuario;                  // Ej: aaaa@gmail.com
	private String password;                 // Ej: 1234
	private SeguridadContrasena seguridad;


	public Contrasena(int id, String servicio, String usuario, String password, SeguridadContrasena seguridad) {
		this.id = id;
		this.servicio = servicio;
		this.usuario = usuario;
		this.password = password;
		this.seguridad = seguridad;
	}


	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getServicio() {
		return servicio;
	}

	public void setServicio(String servicio) {
		this.servicio = servicio;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public SeguridadContrasena getSeguridad() {
		return seguridad;
	}

	public void setSeguridad(SeguridadContrasena seguridad) {
		this.seguridad = seguridad;
	}

	@Override
	public String toString() {
		return "Contrasena [id=" + id + ", servicio=" + servicio + ", usuario=" + usuario + ", password=" + password
				+ ", seguridad=" + seguridad + "]";
	}

	
}
