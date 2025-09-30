package eventosweb.modelo.dao;

import java.util.List;



import eventosweb.modelo.entities.Usuario;



public interface UsuarioDao {

	List<Usuario> todos();
	List<Usuario> porNombreContain(String cadena);
	int insertOne(Usuario usuario);
	Usuario buscarUno(Integer idUsuario);
	Integer eliminarEvento(int idUsuario);
	Usuario alta (Usuario usuario);
	Integer editar(Usuario usuario);
	int actualizar (Usuario usuario);
	Usuario cargar(String email, String password);
	Usuario cargarAdmin(String email, String password);
}
