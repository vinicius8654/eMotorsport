package SENAI.Ipiranga.com.eMotorsport.Service;

import java.nio.charset.Charset;
import java.util.Optional;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.eMotorsport.Repository.UsuarioPilotoRepository;
import SENAI.Ipiranga.com.eMotorsport.model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.model.Piloto;

@Service
public class UsuarioUserService {
	@Autowired
	private UsuarioPilotoRepository repository;
	
	public Piloto CadastrarUsuario(Piloto usuario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder .encode(usuario.getSenha());
		usuario.setSenha(senhaEncoder);
		 if (usuario.getTipo() == null || usuario.getTipo().isBlank()) {
		        usuario.setTipo("USUARIO");
		    }
		return repository.save(usuario);
		
	}
	public Piloto AtualizarPiloto(Piloto usuario) {
		Optional<Piloto> pilotoExistente = repository.findById(usuario.getId());
		if (pilotoExistente.isPresent()) {
			if(usuario.getSenha() != null && !usuario.getSenha().isBlank()) {
				BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
				usuario.setSenha(encoder.encode(usuario.getSenha()));
			}
			else {
				usuario.setSenha(pilotoExistente.get().getSenha());
			}
		}
		return repository.save(usuario);
	}
	
	
	
	public Optional<UsuarioLogin>Logar(Optional<UsuarioLogin>user){
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		Optional<Piloto> usuario = repository.findByNick(user.get().getUsuario());
		if (usuario.isPresent()) {
			if (encoder.matches(user.get(). getSenha(), usuario.get().getSenha())) {
				String auth = user.get().getUsuario()+":"+user.get().getSenha();
				byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")));
				String authHeader = "Basic" + new String(encodedAuth);
				user.get().setToken(authHeader);
				user.get().setId(usuario.get().getId());
				user.get().setNome(usuario.get().getNome());
				user.get().setFoto(usuario.get().getFoto());
				user.get().setTipo(usuario.get().getTipo());
				return user;
				
			}
		}
		return null;
		
	}

	}
