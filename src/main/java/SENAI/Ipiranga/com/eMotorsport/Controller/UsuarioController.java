package SENAI.Ipiranga.com.eMotorsport.Controller;

import java.util.List;
import java.util.Optional;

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

import SENAI.Ipiranga.com.eMotorsport.Repository.UsuarioPilotoRepository;
import SENAI.Ipiranga.com.eMotorsport.Service.UsuarioUserService;
import SENAI.Ipiranga.com.eMotorsport.model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.model.UsuarioPiloto;

@RestController
@CrossOrigin(origins="*", allowedHeaders ="*")
@RequestMapping("/usuario")
public class UsuarioController {
@Autowired
private UsuarioPilotoRepository repository;
@Autowired
private UsuarioUserService UsuarioService;

@GetMapping
public ResponseEntity<List<UsuarioPiloto>> GetAll(){
	return ResponseEntity.ok(repository.findAll());
}

@GetMapping("/{id}")
public ResponseEntity<UsuarioPiloto> getById(@PathVariable long id){
	return repository.findById(id).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
}
@GetMapping("/logar")
public ResponseEntity<UsuarioLogin> autentication(@RequestBody Optional<UsuarioLogin>user){
	return UsuarioService.Logar(user).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
}
@PostMapping("/cadastrar")
public ResponseEntity<UsuarioLogin> post(@RequestBody UsuarioLogin usuario){
	return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioService.CadastrarUsuario(usuario));
}
@PutMapping

public ResponseEntity<UsuarioPiloto> put(@RequestBody UsuarioPiloto usuario){
	return ResponseEntity.ok(repository.save(usuario));
}
@DeleteMapping("/{id}")
public void delete(@PathVariable long id) {
	repository.deleteById(id);
}
}