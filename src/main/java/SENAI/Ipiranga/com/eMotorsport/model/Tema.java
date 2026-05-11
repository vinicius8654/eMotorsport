package SENAI.Ipiranga.com.eMotorsport.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="tema")
public class Tema {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long id;
private String observacao;

@OneToMany(mappedBy = "tema", cascade = CascadeType.ALL)
@JsonIgnoreProperties("tema")
private List<Estatistica> estastica;


public long getId() {
	return id;
}

public void setId(long id) {
	this.id = id;
}

public String getObservacao() {
	return observacao;
}

public void setObservacao(String observacao) {
	this.observacao = observacao;
}

public List<Estatistica> getEstastica() {
	return estastica;
}

public void setEstastica(List<Estatistica> estastica) {
	this.estastica = estastica;
}


}
