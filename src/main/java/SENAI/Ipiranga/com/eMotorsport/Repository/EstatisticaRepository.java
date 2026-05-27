package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.model.Estatistica;

@Repository
public interface EstatisticaRepository extends JpaRepository<Estatistica, Long> {
	List<Estatistica>findAllByPistaContainingIgnoreCase(String Pista);
	List<Estatistica>findAllByCategoriaContainingIgnoreCase(String Categoria);
	List<Estatistica>findAllByTempoContainingIgnoreCase(Date Tempo);
	List<Estatistica>findAllByCarroContainingIgnoreCase(String Carro);
	

}
