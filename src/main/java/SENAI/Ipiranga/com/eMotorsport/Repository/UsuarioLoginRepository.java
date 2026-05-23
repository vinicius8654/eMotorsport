package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.model.UsuarioLogin;


@Repository
public interface UsuarioLoginRepository extends JpaRepository<UsuarioLogin, Long> {
	public List<UsuarioLogin>findALLByNomeContainingIgnoreCase(String nome);
	public Optional<UsuarioLogin>findByUsuarioAndSenha(String usuario, String senha);
	public Optional<UsuarioLogin> findByUsuario(String usuario);

}
