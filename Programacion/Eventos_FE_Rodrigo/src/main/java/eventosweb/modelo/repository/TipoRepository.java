package eventosweb.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import eventosweb.modelo.entities.Perfil;
import eventosweb.modelo.entities.Tipo;

public interface TipoRepository extends JpaRepository<Tipo, Integer>{
	
	public List<Tipo> findByNombreContaining(String cadena);
	
	//@Query("from Tipo t where t.nombre like ?1")
	//public List<Tipo> findByTipo(String cadena);
	
	

}
