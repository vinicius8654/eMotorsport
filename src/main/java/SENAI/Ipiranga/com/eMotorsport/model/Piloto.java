package SENAI.Ipiranga.com.eMotorsport.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name="UsuarioPiloto")
@JsonPropertyOrder({"id", "nome","senha","token","nick", "foto", "categoria", "jogo", "tipo", "estatistica"})
public class Piloto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private String nome;
private String nick;
private String foto;
private String categoria;
private String jogo;
private String senha;
private String token;
private String tipo;

@OneToMany(mappedBy = "usuario", cascade = CascadeType.REMOVE)
@JsonIgnoreProperties("usuario")
private List<Estatistica> estatistica;

public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public String getNick() {
	return nick;
}
public void setNick(String nick) {
	this.nick = nick;
}
public String getFoto() {
	return foto;
}
public void setFoto(String foto) {
	this.foto = foto;
}
public String getCategoria() {
	return categoria;
}
public void setCategoria(String categoria) {
	this.categoria = categoria;
}
public String getJogo() {
	return jogo;
}
public void setJogo(String jogo) {
	this.jogo = jogo;
}
public List<Estatistica> getEstatistica() {
	return estatistica;
}
public void setEstatistica(List<Estatistica> estatistica) {
	estatistica = estatistica;
}
public String getSenha() {
	return senha;
}
public void setSenha(String senha) {
	this.senha = senha;
}
public String getToken() {
	return token;
}
public void setToken(String token) {
	this.token = token;
}
public String getTipo() {
	return tipo;
}
public void setTipo(String tipo) {
	this.tipo = tipo;
}



}
