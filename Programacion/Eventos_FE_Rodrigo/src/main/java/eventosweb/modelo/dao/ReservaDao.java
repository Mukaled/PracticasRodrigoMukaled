package eventosweb.modelo.dao;

import java.util.List;

import eventosweb.modelo.entities.Reserva;

public interface ReservaDao {

	List<Reserva> buscarPorEvento(int idEvento);
	List<Reserva> buscarPoridUsuario(int idUsuario);
	List<Reserva> buscarPorEmail(String email);
	Reserva buscarUno(int idReserva);
	int delete (Integer idReserva);
	int actualizarReserva (Reserva reserva);
	Reserva altaReserva(Reserva reserva);
}
