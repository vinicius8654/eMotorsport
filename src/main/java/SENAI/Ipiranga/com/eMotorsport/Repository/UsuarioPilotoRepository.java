package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.model.Piloto;

@Repository
public interface UsuarioPilotoRepository extends JpaRepository<Piloto, Long> {
	public List<Piloto>findAllByNomeContainingIgnoreCase(String Nome);
	public Optional<Piloto>findByNickAndSenha(String Nick, String Senha);
	public Optional<Piloto> findByNick(String Nick);

}
