package SENAI.Ipiranga.com.eMotorsport.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.eMotorsport.Repository.UsuarioPilotoRepository;
import SENAI.Ipiranga.com.eMotorsport.model.UsuarioPiloto;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
@Autowired
private UsuarioPilotoRepository userRepository;

@Override
public UserDetails loadUserByUsername (String nick) throws UsernameNotFoundException {
	Optional<UsuarioPiloto> user = userRepository.findByNick(nick);
	user.orElseThrow(()-> new UsernameNotFoundException(nick + "Not Found"));
	return user.map(UserDetailsImpl::new).get();
	
}
}
