package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import domain.Contrasena;
import domain.SeguridadContrasena;

// Gestiona la base de datos SQLite de la aplicación.
// Operaciones CRUD: Crear (insertar), Leer (obtener/buscar), Actualizar y Borrar.
public class GestorBD {

	// Ruta del fichero de la base de datos. Si no existe, SQLite lo crea solo
	// en la carpeta desde la que se ejecuta el programa (la raíz del proyecto en Eclipse).
	private static final String DB_URL = "jdbc:sqlite:javault.db";

	// Abre una conexión con la base de datos
	public static Connection conectar() throws SQLException {
		return DriverManager.getConnection(DB_URL);
	}

	// Crea la tabla si no existe. Hay que llamarlo UNA vez al arrancar el programa.
	public static void inicializarBD() {
		String sql = "CREATE TABLE IF NOT EXISTS contrasenas ("
				+ " id        INTEGER PRIMARY KEY AUTOINCREMENT," // número único automático
				+ " servicio  TEXT NOT NULL,"                      // obligatorio
				+ " usuario   TEXT NOT NULL,"                      // obligatorio
				+ " password  TEXT NOT NULL,"                      // obligatorio
				+ " seguridad TEXT,"                               // DEBIL/MEDIA/FUERTE (opcional)
				+ " UNIQUE(servicio, usuario)"                     // no repetir la misma cuenta
				+ ");";

		try (Connection conn = conectar();
				Statement stmt = conn.createStatement()) {
			stmt.execute(sql);
			System.out.println("Base de datos inicializada correctamente.");
		} catch (SQLException e) {
			System.err.println("Error al inicializar la base de datos: " + e.getMessage());
		}
	}

	// ---------- CREAR ----------
	// Guarda una contraseña nueva. Devuelve true si se ha guardado.
	public static boolean insertarContrasena(Contrasena c) {
		String sql = "INSERT INTO contrasenas(servicio, usuario, password, seguridad) VALUES(?, ?, ?, ?)";

		try (Connection conn = conectar();
				PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			pstmt.setString(1, c.getServicio());
			pstmt.setString(2, c.getUsuario());
			pstmt.setString(3, c.getPassword());
			pstmt.setString(4, c.getSeguridadContrasena() == null ? null : c.getSeguridadContrasena().name());
			pstmt.executeUpdate();

			// Recuperamos el id que ha generado la BD y se lo ponemos al objeto
			try (ResultSet claves = pstmt.getGeneratedKeys()) {
				if (claves.next()) {
					c.setId(claves.getInt(1));
				}
			}
			return true;
		} catch (SQLException e) {
			System.err.println("Error al insertar contraseña: " + e.getMessage());
			return false;
		}
	}

	// ---------- LEER ----------
	// Devuelve todas las contraseñas ordenadas por servicio
	public static List<Contrasena> obtenerContrasenas() {
		String sql = "SELECT id, servicio, usuario, password, seguridad FROM contrasenas ORDER BY servicio";
		List<Contrasena> lista = new ArrayList<>();

		try (Connection conn = conectar();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			while (rs.next()) {
				lista.add(leerFila(rs));
			}
		} catch (SQLException e) {
			System.err.println("Error al consultar la base de datos: " + e.getMessage());
		}
		return lista;
	}

	// Busca contraseñas cuyo servicio o usuario contenga el texto (para el buscador de la bóveda)
	public static List<Contrasena> buscarContrasenas(String texto) {
		String sql = "SELECT id, servicio, usuario, password, seguridad FROM contrasenas"
				+ " WHERE servicio LIKE ? OR usuario LIKE ? ORDER BY servicio";
		List<Contrasena> lista = new ArrayList<>();

		try (Connection conn = conectar();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			String patron = "%" + texto + "%"; // % = "cualquier cosa" en SQL
			pstmt.setString(1, patron);
			pstmt.setString(2, patron);
			try (ResultSet rs = pstmt.executeQuery()) {
				while (rs.next()) {
					lista.add(leerFila(rs));
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al buscar contraseñas: " + e.getMessage());
		}
		return lista;
	}

	// ---------- ACTUALIZAR ----------
	// Modifica una contraseña ya guardada (se identifica por su id)
	public static boolean actualizarContrasena(Contrasena c) {
		String sql = "UPDATE contrasenas SET servicio = ?, usuario = ?, password = ?, seguridad = ? WHERE id = ?";

		try (Connection conn = conectar();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, c.getServicio());
			pstmt.setString(2, c.getUsuario());
			pstmt.setString(3, c.getPassword());
			pstmt.setString(4, c.getSeguridadContrasena() == null ? null : c.getSeguridadContrasena().name());
			pstmt.setInt(5, c.getId());
			return pstmt.executeUpdate() > 0;
		} catch (SQLException e) {
			System.err.println("Error al actualizar la contraseña: " + e.getMessage());
			return false;
		}
	}

	// ---------- BORRAR ----------
	public static boolean eliminarContrasena(int id) {
		String sql = "DELETE FROM contrasenas WHERE id = ?";

		try (Connection conn = conectar();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setInt(1, id);
			return pstmt.executeUpdate() > 0;
		} catch (SQLException e) {
			System.err.println("Error al eliminar la contraseña: " + e.getMessage());
			return false;
		}
	}

	// Convierte la fila actual del ResultSet en un objeto Contrasena
	private static Contrasena leerFila(ResultSet rs) throws SQLException {
		String seg = rs.getString("seguridad");
		return new Contrasena(
				rs.getInt("id"),
				rs.getString("servicio"),
				rs.getString("usuario"),
				rs.getString("password"),
				seg == null ? null : SeguridadContrasena.valueOf(seg));
	}
}
