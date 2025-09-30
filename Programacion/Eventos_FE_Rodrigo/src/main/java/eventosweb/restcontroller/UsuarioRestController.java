package eventosweb.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import eventosweb.modelo.dao.UsuarioDao;
import eventosweb.modelo.entities.Usuario;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/usuario")
public class UsuarioRestController {
	@Autowired
	private UsuarioDao udao;
	
	@GetMapping("/todos")
	public List<Usuario> todos(){
		return udao.todos();
	}
	
	@GetMapping("/nombre/{cadena}")
	public List<Usuario> subcadena(@PathVariable String cadena){
		return udao.porNombreContain(cadena);
	}
	
	@GetMapping("/uno/{idUsuario}")
	public Usuario uno(@PathVariable Integer idUsuario){
		return udao.buscarUno(idUsuario);
	}
	
	@PostMapping("/alta")
	public int alta(@RequestBody Usuario usuario){
		int resultado = udao.insertOne(usuario); // Llamada al DAO
	    return resultado; // Retornamos el resultado de la inserción
	}

	@DeleteMapping("/eliminar/{idUsuario}")
	public Integer Eliminar(@PathVariable int idUsuario){
		return udao.eliminarEvento(idUsuario);
	}

	@PutMapping("/editar")
	public Integer editar(@RequestBody Usuario usuario) {
		return udao.editar(usuario);
	}
	
	@PostMapping("/actualizar")
	public int actualizar(@RequestBody Usuario usuario) {
		return udao.actualizar(usuario);
	}
	
	@PostMapping("/login")
	public ResponseEntity<Usuario> login(@RequestBody Usuario usuario) {
	    // Intentamos cargar al usuario con el email y la contraseña
	    Usuario usuarioNuevo = udao.cargar(usuario.getEmail(), usuario.getPassword());

	    if (usuarioNuevo != null) {
	        // Devolvemos el usuario completo (con el perfil) si la autenticación es exitosa
	        return ResponseEntity.ok(usuarioNuevo);  // OK: 200
	    } else {
	        // Si no se encuentra el usuario o el perfil no es cliente, respondemos con error
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);  // Unauthorized: 401
	    }
	}
	
	@PostMapping("/loginAdmin")
	public ResponseEntity<Integer> loginAdmin(@RequestBody Usuario usuario) {
	    // Buscamos al administrador por email y contraseña
	    Usuario usuarioNuevo = udao.cargarAdmin(usuario.getEmail(), usuario.getPassword());

	    if (usuarioNuevo != null) {
	        // Si el perfil es administrador (ID_PERFIL = 1)
	        return ResponseEntity.ok(2); // 2: Login exitoso de administrador
	    }

	    // Si no se encuentra el usuario o el perfil no es admin
	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(0); // 0: Login fallido
	}

	}

