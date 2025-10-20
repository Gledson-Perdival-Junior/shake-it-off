package shakeItOff;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Desafio {
	
	private HashMap <String, Usuario> integrantes;
	private HashMap <String, List<CheckIn>> checkins;
	private ArrayList<Usuario> ranking;
	private ArrayList<Double> pontuacaoRankeada;
	private String idUsuario;
	private String nomeUsuario;
	private String senha;
	private String titulo;
	private String descricao;
	private LocalDate inicio;
	private LocalDate fim;
	private int metaDiariaMin;
	private String estrategiaPontuacao;
	private String idDesafio;
	private String estado;
	
	public Desafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio, LocalDate fim, int metaDiariaMin, String estrategiaPontuacao) {
		this.integrantes = new HashMap<>();
		this.checkins = new HashMap<>();
		this.ranking = new ArrayList<>();
		this.idUsuario = idUsuario;
		this.senha = senha;
		this.titulo = titulo;
		this.descricao = descricao;
		this.inicio = inicio;
		this.fim = fim;
		this.metaDiariaMin = metaDiariaMin;
		this.estrategiaPontuacao = estrategiaPontuacao;
		this.estado = "";
		this.pontuacaoRankeada = new ArrayList<>();
	}
	
	
	public HashMap<String, Usuario> getIntegrantes(){
		return integrantes;
	}
	
	public Usuario getIntegrante(String idUsuario) {
		return integrantes.get(idUsuario);
	}
	
	public String getNomeUsuario() {
		return nomeUsuario;
	}

	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	public String getIdDesafio() {
		return idDesafio;
	}

	public void setIdDesafio(String idDesafio) {
		this.idDesafio = idDesafio;
	}

	public String getIdUsuario() {
		return idUsuario;
	}

	public String getTitulo() {
		return titulo;
	}
	
	public String getSenha() {
		return senha;
	}

	public String getDescricao() {
		return descricao;
	}

	public LocalDate getInicio() {
		return inicio;
	}

	public LocalDate getFim() {
		return fim;
	}

	public int getMetaDiariaMin() {
		return metaDiariaMin;
	}

	public String getEstrategiaPontuacao() {
		return estrategiaPontuacao;
	}
	
	public void addCheckin(String idUsuario, CheckIn checkin) {
		List<CheckIn> lista = checkins.get(idUsuario);	

		if (lista == null) {
			lista = new ArrayList<CheckIn>();
			checkins.put(idUsuario, lista);
		}
		lista.add(checkin);
	}
	
	public List<CheckIn> getCheckins() {
		List<CheckIn> checkinList = new ArrayList<>();
		for(List<CheckIn> c : checkins.values()) {
			checkinList.addAll(c);
		}
		return checkinList;
	}
	
	public List<CheckIn> getCheckins(String idUsuario) {
		return checkins.get(idUsuario);
	}
	
	public CheckIn getCheckin(String IdCheckin) {
		List<CheckIn> checkinList = getCheckins();
		
		for(CheckIn c : checkinList) {
			if(c.getId().equals(IdCheckin)){
				return c;
			}
		}
		return null;
	}
	
	public void setEstado(String e) {
		this.estado = e;
	}
	
	public String getEstado() {
		return this.estado;
	}
	
	public ArrayList<Usuario> getRanking() {
		return this.ranking;
	}
	
	public ArrayList<Double> getPontuacaoRankeada() {
		return this.pontuacaoRankeada;
	}
	
	@Override
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		return this.estado + " [" + idDesafio + "] " + titulo + " " + " (" + inicio.format(formatter) + " a " + fim.format(formatter) + "), criado por: " +  nomeUsuario + "\n" + descricao + "\nMeta diária mínima: " + metaDiariaMin + "min; Pontuação por: " + estrategiaPontuacao;
	}
	
}
