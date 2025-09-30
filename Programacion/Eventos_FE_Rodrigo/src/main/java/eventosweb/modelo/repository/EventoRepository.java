package eventosweb.modelo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import eventosweb.modelo.entities.Destacado;
import eventosweb.modelo.entities.EstadoEvento;
import eventosweb.modelo.entities.Evento;


public interface EventoRepository extends JpaRepository<Evento, Integer>{
	
	public List<Evento> findByNombreContaining(String cadena);
	public List<Evento> findByEstado(EstadoEvento estado);
	public List<Evento> findByDestacado(Destacado destacado);
	public List<Evento> findByEstadoAndDestacado(EstadoEvento estado, Destacado destacado);
	
	//@Query("from Evento e where e.nombre like ?1")
	//public List<Evento> findByEvento(String cadena);
	
	

}
