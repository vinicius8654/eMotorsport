package SENAI.Ipiranga.com.eMotorsport.Controller;

import java.util.Date;
import java.util.List;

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

import SENAI.Ipiranga.com.eMotorsport.Repository.EstatisticaRepository;
import SENAI.Ipiranga.com.eMotorsport.model.Estatistica;

@RestController
@CrossOrigin(origins="*", allowedHeaders = "*")
@RequestMapping("/estatistica")

public class EstatisticaController {
@Autowired
private EstatisticaRepository repository;
	
@GetMapping
public ResponseEntity<List<Estatistica>>gerAll(){
	return ResponseEntity.ok(repository.findAll());
}
@GetMapping("/{id}")
public ResponseEntity<Estatistica> getById(@PathVariable long id){
	return repository.findById(id).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
}
@GetMapping("/pista/{pista}")
public ResponseEntity<List<Estatistica>>findAllByPista(@PathVariable String Pista){
	return ResponseEntity.ok(repository.findAllByPistaContainingIgnoreCase(Pista));
}
@GetMapping("/categoria/{categoria}")
public ResponseEntity<List<Estatistica>>findAllByCategoria(@PathVariable String Categoria){
	return ResponseEntity.ok(repository.findAllByCategoriaContainingIgnoreCase(Categoria));
}
@GetMapping("/tempo/{tempo}")
public ResponseEntity<List<Estatistica>>findAllByTempo(@PathVariable Date Tempo){
	return ResponseEntity.ok(repository.findAllByTempoContainingIgnoreCase(Tempo));
}
@GetMapping("/carro/{carro}")
public ResponseEntity<List<Estatistica>>findAllByCarro(@PathVariable String Carro){
	return ResponseEntity.ok(repository.findAllByCarroContainingIgnoreCase(Carro));
}
@PostMapping
public ResponseEntity<Estatistica> post(@RequestBody Estatistica estatistica){
	return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(estatistica));
}
@PutMapping
public ResponseEntity<Estatistica> put(@RequestBody Estatistica estatistica){
	return ResponseEntity.status(HttpStatus.OK).body(repository.save(estatistica));
}
@DeleteMapping("/{id}")
public void delete(@PathVariable long id) {
	repository.deleteById(id);
}
}