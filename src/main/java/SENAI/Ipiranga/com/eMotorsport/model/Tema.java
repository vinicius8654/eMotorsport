package SENAI.Ipiranga.com.eMotorsport.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="tema")
@JsonPropertyOrder({"id", "tipo", "estatistica"}) 
public class Tema {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private long id;
private String tipo;

@OneToMany(mappedBy = "tema", cascade = CascadeType.ALL)
@JsonIgnoreProperties("tema")
private List<Estatistica> estatistica;


public long getId() {
	return id;
}

public void setId(long id) {
	this.id = id;
}

public String getTipo() {
	return tipo;
}

public void setTipo(String tipo) {
	this.tipo = tipo;
}

public List<Estatistica> getEstatistica() {
	return estatistica;
}

public void setEstatistica(List<Estatistica> estatistica) {
	this.estatistica = estatistica;
}


}
