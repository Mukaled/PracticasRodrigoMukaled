package eventosweb.modelo.dao;

import java.util.List;

import eventosweb.modelo.entities.Destacado;
import eventosweb.modelo.entities.EstadoEvento;
import eventosweb.modelo.entities.Evento;

public interface EventoDao {

	List<Evento> todos();
	List<Evento> porNombreContain(String cadena);
	Evento insertOne(Evento evento);
	Evento buscarUno(Integer idEvento);
	Integer eliminarEvento(int idEvento);
	Evento alta (Evento evento);
	Integer editar(Evento evento);
    List<Evento> filtrarPorEstado(EstadoEvento estado);
    List<Evento> filtrarPorDestacado(Destacado destacado);
    List<Evento> filtrarPorAmbos(EstadoEvento estado, Destacado destacado);
	
}
