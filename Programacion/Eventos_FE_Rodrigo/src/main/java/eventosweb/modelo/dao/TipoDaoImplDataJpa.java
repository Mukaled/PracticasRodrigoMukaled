package eventosweb.modelo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import eventosweb.modelo.entities.Tipo;
import eventosweb.modelo.repository.TipoRepository;
@Service
public class TipoDaoImplDataJpa implements TipoDao{
	@Autowired
	private TipoRepository trepo;
	@Override
	public List<Tipo> todos() {
		// TODO Auto-generated method stub
		return trepo.findAll();
	}
	@Override
	public List<Tipo> porNombreContain(String cadena) {
		// TODO Auto-generated method stub
		return trepo.findByNombreContaining(cadena);
	}
	@Override
	public Tipo insertOne(Tipo tipo) {
		try {
			return trepo.save(tipo);
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	@Override
	public Tipo buscarUno(Integer idTipo) {
		// TODO Auto-generated method stub
		return trepo.findById(idTipo).orElse(null);
	}
	

	@Override
	public Integer eliminarTipo(int idTipo) {
		int filas = 0;
		if(trepo.existsById(idTipo)) {
		try {
			trepo.deleteById(idTipo);
			filas = 1;
		}catch (Exception e) {
			System.out.println(e.getMessage());
			filas = -1;
		}
	}else
		filas = 0;
	return filas;
	}
	

	}

