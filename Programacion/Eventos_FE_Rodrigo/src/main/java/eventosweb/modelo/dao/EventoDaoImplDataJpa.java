package eventosweb.modelo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eventosweb.modelo.entities.Destacado;
import eventosweb.modelo.entities.EstadoEvento;
import eventosweb.modelo.entities.Evento;
import eventosweb.modelo.entities.Perfil;
import eventosweb.modelo.repository.EventoRepository;
import eventosweb.modelo.repository.PerfilRepository;
@Service
public class EventoDaoImplDataJpa implements EventoDao{
	@Autowired
	private EventoRepository erepo;
	@Override
	public List<Evento> todos() {
		// TODO Auto-generated method stub
		return erepo.findAll();
	}
	@Override
	public List<Evento> porNombreContain(String cadena) {
		// TODO Auto-generated method stub
		return erepo.findByNombreContaining(cadena);
	}
	@Override
	public Evento insertOne(Evento evento) {
		try {
			return erepo.save(evento);
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	@Override
	public Evento buscarUno(Integer idEvento) {
		// TODO Auto-generated method stub
		return erepo.findById(idEvento).orElse(null);
	}
	@Override
	public Integer eliminarEvento(int idEvento) {
		int filas = 0;
		if(erepo.existsById(idEvento)) {
		try {
			erepo.deleteById(idEvento);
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
	public Evento alta(Evento evento) {
		 try {
		        return erepo.save(evento);
		    } catch(Exception e) {
		        e.printStackTrace();
		        return null;
		    }
	}
	@Override
	public Integer editar(Evento evento) {
		 try {
		        if (evento.getIdEvento() != null && erepo.existsById(evento.getIdEvento())) {
		        	 erepo.save(evento);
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
		 public List<Evento> filtrarPorEstado(EstadoEvento estado) {
		     return erepo.findByEstado(estado);
		 }

		 @Override
		 public List<Evento> filtrarPorDestacado(Destacado destacado) {
		     return erepo.findByDestacado(destacado);
		 }

		 @Override
		 public List<Evento> filtrarPorAmbos(EstadoEvento estado, Destacado destacado) {
		     return erepo.findByEstadoAndDestacado(estado, destacado);
		 }

	
}
