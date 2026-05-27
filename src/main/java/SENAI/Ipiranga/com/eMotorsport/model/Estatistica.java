package SENAI.Ipiranga.com.eMotorsport.model;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="estatistica")
public class Estatistica {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private String pista;
private String observacao;
private Date tempo;
private String categoria;
private String carro;

@Temporal(TemporalType.TIMESTAMP)
private Date data = new java.sql.Date(System.currentTimeMillis());

@ManyToOne
@JsonIgnoreProperties("estatistica")
private Tema tema;

@ManyToOne
@JsonIgnoreProperties("estatistica")
private UsuarioPiloto usuario;

public long getId() {
	return id;
}

public void setId(long id) {
	this.id = id;
}

public String getPista() {
	return pista;
}

public void setPista(String pista) {
	this.pista = pista;
}

public String getObservacao() {
	return observacao;
}

public void setObservacao(String observacao) {
	this.observacao = observacao;
}

public Date getTempo() {
	return tempo;
}

public void setTempo(Date tempo) {
	this.tempo = tempo;
}

public String getCategoria() {
	return categoria;
}

public void setCategoria(String categoria) {
	this.categoria = categoria;
}

public Date getData() {
	return data;
}

public void setData(Date data) {
	this.data = data;
}

public Tema getTema() {
	return tema;
}

public void setTema(Tema tema) {
	this.tema = tema;
}

public UsuarioPiloto getUsuario() {
	return usuario;
}

public void setUsuario(UsuarioPiloto usuario) {
	this.usuario = usuario;
}

public String getCarro() {
	return carro;
}

public void setCarro(String carro) {
	this.carro = carro;
}




}
