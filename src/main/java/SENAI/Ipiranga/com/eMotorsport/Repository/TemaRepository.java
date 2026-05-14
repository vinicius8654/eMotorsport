package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.model.Tema;

@Repository
public interface TemaRepository extends JpaRepository<Tema, Long> {
	public List<Tema>findAllByObservacaoContainingIgnoreCase(String observacao);
	public List<Tema> findById(long id);

}
