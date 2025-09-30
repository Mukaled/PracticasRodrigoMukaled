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

import eventosweb.modelo.dao.ReservaDao;
import eventosweb.modelo.dto.ReservaDto;
import eventosweb.modelo.entities.Evento;
import eventosweb.modelo.entities.Reserva;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/reservas")
public class ReservaRestController {

	@Autowired
	private ReservaDao rdao;
	
	@GetMapping("/evento/{idEvento}")
	public List<ReservaDto> porEvento(@PathVariable int idEvento){
		
		return ReservaDto.convertList(rdao.buscarPorEvento(idEvento)); 
	}
	

    // Nueva ruta para reservas por idUsuario
    @GetMapping("/usuario/{idUsuario}")
    public List<ReservaDto> porUsuario(@PathVariable int idUsuario) {
        return ReservaDto.convertList(rdao.buscarPoridUsuario(idUsuario));
    }

    // Nueva ruta para reservas por email
    @GetMapping("/email/{email}")
    public List<ReservaDto> porEmail(@PathVariable String email) {
        return ReservaDto.convertList(rdao.buscarPorEmail(email));
    }
    
    @DeleteMapping("/{idReserva}")
    public ResponseEntity<Void> delete(@PathVariable Integer idReserva) {
        int filas = rdao.delete(idReserva);
        if (filas > 0) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build();  // 404 Not Found
        }
    }

    
    @PutMapping("/actualizarReserva")
    public ResponseEntity<String> actualizar(@RequestBody Reserva reserva) {
        int filas = rdao.actualizarReserva(reserva);
        if (filas == 1) {
            return ResponseEntity.ok("Reserva actualizada");
        } else if (filas == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Reserva no encontrada o cantidad inválida");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error interno al actualizar");
        }
    }

    
    @PostMapping("/altaReserva")
	public Reserva alta(@RequestBody Reserva reserva){
		return rdao.altaReserva(reserva);
	}
}
