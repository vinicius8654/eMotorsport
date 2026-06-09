package SENAI.Ipiranga.com.eMotorsport.Security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import SENAI.Ipiranga.com.eMotorsport.model.UsuarioPiloto;

public class UserDetailsImpl implements UserDetails{
	private static final long serialVersionUID = 1L;
	
	private String nick;
	private String password;
	private List<GrantedAuthority> authorities;
	
	public UserDetailsImpl(UsuarioPiloto user) {
		this.nick = user.getNick();
		this.password = user.getSenha();

	}
	public UserDetailsImpl() {}
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return null;
	}


}
