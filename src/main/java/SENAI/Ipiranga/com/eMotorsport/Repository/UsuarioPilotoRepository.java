package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.model.UsuarioPiloto;

@Repository
public interface UsuarioPilotoRepository extends JpaRepository<UsuarioPiloto, Long> {
	public List<UsuarioPiloto>findAllByNomeContainingIgnoreCase(String Nome);
	public Optional<UsuarioPiloto>findByNickAndSenha(String Nick, String Senha);
	public Optional<UsuarioPiloto> findByNick(String Nick);

}
