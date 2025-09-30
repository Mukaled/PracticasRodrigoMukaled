package eventosweb.modelo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import eventosweb.modelo.entities.Usuario;
import eventosweb.modelo.repository.UsuarioRepository;

@Repository
public class UsuarioDaoImplDataJpa implements UsuarioDao{
	@Autowired
	private UsuarioRepository urepo;
	@Override
	public List<Usuario> todos() {
		// TODO Auto-generated method stub
		return urepo.findAll();
	}

	@Override
	public List<Usuario> porNombreContain(String cadena) {
		// TODO Auto-generated method stub
		return urepo.findByNombreContaining(cadena);
	}

	@Override
	public int insertOne(Usuario usuario) {
		int filas = 0;
		if(usuario.getIdUsuario() != null && urepo.existsById(usuario.getIdUsuario())) {
			filas = -1;
		}else {
			try {
				urepo.save(usuario);
				filas = 1;
			}catch(Exception e) {
				e.printStackTrace();
				filas = 0;
			}
		}
		return filas;	
	}

	@Override
	public Usuario buscarUno(Integer idUsuario) {
		// TODO Auto-generated method stub
		return urepo.findById(idUsuario).orElse(null);
	}

	@Override
	public Integer eliminarEvento(int idUsuario) {
		int filas = 0;
		if(urepo.existsById(idUsuario)) {
		try {
			urepo.deleteById(idUsuario);
			filas = 1;
		}catch (Exception e) {
			System.out.println(e.getMessage());
			filas = -1;
		}
	}else
		filas = 0;
	return filas;
	}

	@Override
	public Usuario alta(Usuario usuario) {
		 try {
		        return urepo.save(usuario);
		    } catch(Exception e) {
		        e.printStackTrace();
		        return null;
		    }
	}

	@Override
	public Integer editar(Usuario usuario) {
	    try {
	        if (usuario.getIdUsuario() != null && urepo.existsById(usuario.getIdUsuario())) {
	            urepo.save(usuario);
	            return 1;
	        } else {
	            return -1;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}

	@Override
	public int actualizar(Usuario usuario) {
	    System.out.println("Actualizar usuario: " + usuario);
	    int filas = 0;
	    if(urepo.existsById(usuario.getIdUsuario())) {
	        try {
	            urepo.save(usuario);
	            filas = 1;
	        } catch(Exception e) {
	            e.printStackTrace();
	            filas = -1;
	        }
	    } else {
	        filas = 0;
	    }
	    return filas;
	}


	@Override
	public Usuario cargar(String email, String password) {
	    // Buscamos al usuario por correo y contraseña
	    Usuario usuario = urepo.findByEmailAndPassword(email, password);
	    
	    // Imprime el usuario para depuración
	    System.out.println("Usuario encontrado: " + usuario);

	    if (usuario != null && usuario.getPerfil() != null && usuario.getPerfil().getIdPerfil() == 2) {
	        return usuario; // Devolvemos el usuario si es un CLIENTE
	    } else {
	        return null; // Si el usuario no es CLIENTE o no existe, no lo autenticamos
	    }
	}
	
	public Usuario cargarAdmin(String email, String password) {
	    // Buscar al usuario por el email
	    Usuario usuario = urepo.findByEmailAndPassword(email , password);

	    if (usuario != null && usuario.getPerfil().getIdPerfil() == 1) {
	        // Login exitoso para administrador
	        return usuario; 
	    }
	    return null; // Usuario no encontrado o no es admin
	}



}




