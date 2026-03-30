package com.bruna.br.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tb_alunos")
public class Aluno {
	
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nome;
	private Integer idade;
	private String genero;
	private String email;
	private String telefone;
	private LocalDate datNascimento;
	private String curso;
	private String periodo;
	private Boolean ativo;
	private double notaMedia;
	private String filmeFavorito;
	private String serieFavorito;
	private String corFavorito;
	private String animalFavorito;
	private String musicaFavorito;
	private String numeroFavorito;
	private String githhub;
	private String linkedin;

	public Aluno() {
		
	}

	public Aluno(Long id, String nome, Integer idade, String genero, String email, String telefone, LocalDate datNascimento,
			String curso, String periodo, Boolean ativo, double notaMedia, String filmeFavorito, String serieFavorito,
			String corFavorito, String animalFavorito, String musicaFavorito, String numeroFavorito, String githhub,
			String linkedin) {
		super();
		this.id = id;
		this.nome = nome;
		this.idade = idade;
		this.genero = genero;
		this.email = email;
		this.telefone = telefone;
		this.datNascimento = datNascimento;
		this.curso = curso;
		this.periodo = periodo;
		this.ativo = ativo;
		this.notaMedia = notaMedia;
		this.filmeFavorito = filmeFavorito;
		this.serieFavorito = serieFavorito;
		this.corFavorito = corFavorito;
		this.animalFavorito = animalFavorito;
		this.musicaFavorito = musicaFavorito;
		this.numeroFavorito = numeroFavorito;
		this.githhub = githhub;
		this.linkedin = linkedin;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public LocalDate getDatNascimento() {
		return datNascimento;
	}

	public void setDatNascimento(LocalDate datNascimento) {
		this.datNascimento = datNascimento;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public double getNotaMedia() {
		return notaMedia;
	}

	public void setNotaMedia(double notaMedia) {
		this.notaMedia = notaMedia;
	}

	public String getFilmeFavorito() {
		return filmeFavorito;
	}

	public void setFilmeFavorito(String filmeFavorito) {
		this.filmeFavorito = filmeFavorito;
	}

	public String getSerieFavorito() {
		return serieFavorito;
	}

	public void setSerieFavorito(String serieFavorito) {
		this.serieFavorito = serieFavorito;
	}

	public String getCorFavorito() {
		return corFavorito;
	}

	public void setCorFavorito(String corFavorito) {
		this.corFavorito = corFavorito;
	}

	public String getAnimalFavorito() {
		return animalFavorito;
	}

	public void setAnimalFavorito(String animalFavorito) {
		this.animalFavorito = animalFavorito;
	}

	public String getMusicaFavorito() {
		return musicaFavorito;
	}

	public void setMusicaFavorito(String musicaFavorito) {
		this.musicaFavorito = musicaFavorito;
	}

	public String getNumeroFavorito() {
		return numeroFavorito;
	}

	public void setNumeroFavorito(String numeroFavorito) {
		this.numeroFavorito = numeroFavorito;
	}

	public String getGithhub() {
		return githhub;
	}

	public void setGithhub(String githhub) {
		this.githhub = githhub;
	}

	public String getLinkedin() {
		return linkedin;
	}

	public void setLinkedin(String linkedin) {
		this.linkedin = linkedin;
	}
}
