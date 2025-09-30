package eventosweb.modelo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import eventosweb.modelo.entities.Reserva;
import eventosweb.modelo.repository.ReservaRepository;

@Service
public class ReservaDaoImplDataJpaMy8 implements ReservaDao {

	@Autowired
	private ReservaRepository rrepo;
	
	@Override
	public List<Reserva> buscarPorEvento(int idEvento) {
		// TODO Auto-generated method stub
		return rrepo.findByEvento_IdEvento(idEvento);
	}

	@Override
	public List<Reserva> buscarPoridUsuario(int idUsuario) {
	    return rrepo.findByUsuario_IdUsuario(idUsuario);
	}

	@Override
	public List<Reserva> buscarPorEmail(String email) {
	    return rrepo.findByUsuario_Email(email);
	}


	@Override
	public Reserva buscarUno(int idReserva) {
		// TODO Auto-generated method stub
		return rrepo.findById(idReserva).orElse(null);
	}

	@Override
	public int delete(Integer idReserva) {
		int filas = 0;
		if(rrepo.existsById(idReserva)) {
			try {
				rrepo.deleteById(idReserva);
				filas = 1;
			} catch(Exception e){
				e.printStackTrace();
				filas = -1;
			}
		}else
			filas = 0;
		return filas;
	}

	@Override
	public int actualizarReserva(Reserva reserva) {
	    int filas = 0;
	    if (rrepo.existsById(reserva.getIdReserva())) {
	        if (reserva.getCantidad() > 10) {
	            return 0; // validar cantidad max 10
	        }
	        try {
	            Reserva existente = rrepo.getReferenceById(reserva.getIdReserva());
	            existente.setCantidad(reserva.getCantidad());
	            existente.setObservaciones(reserva.getObservaciones());  // actualizar observaciones también
	            rrepo.save(existente);
	            filas = 1;
	        } catch (Exception e) {
	            e.printStackTrace();
	            filas = -1;
	        }
	    } else {
	        filas = 0;
	    }
	    return filas;
	}


	@Override
	public Reserva altaReserva(Reserva reserva) {
		 try {
		        return rrepo.save(reserva);
		    } catch(Exception e) {
		        e.printStackTrace();
		        return null;
		    }
	}

	
}
