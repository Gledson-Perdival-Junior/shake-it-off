package shakeItOff;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CheckIn implements Comparable<CheckIn> {
	private String idCheckin;
	private LocalDateTime dataHora;
	private String atividade; 
	private int duracaoMin;
	private String intensidade;
	private int calorias;
	private int distancia;
	private String idUsuario;
	private String nomeUsuario;
	private Set<String> likesUsuarios;
	private Map<Usuario, String> comentarios;
	
	public CheckIn(String idCheckin, String idUsuario, String nomeUsuario, LocalDateTime dataHora, String atividade, int duracaoMin, String intensidade, int calorias, int
			distancia) {
		this.idCheckin = idCheckin;
		this.dataHora = dataHora;
		this.atividade = atividade;
		this.duracaoMin = duracaoMin;
		this.intensidade = intensidade;
		this.calorias = calorias;
		this.distancia = distancia;
		this.idUsuario = idUsuario;
		this.nomeUsuario = nomeUsuario;
		this.likesUsuarios = new HashSet<>();
		this.comentarios = new HashMap<>();
	}
	
	public String getId() {
		return idCheckin;
	}
	
	public String getAtividade() {
		return atividade;
	}
	
	public LocalDateTime getData() {
		return dataHora;
	}
	
    public int compareTo(CheckIn outro) {
        // comparando pela data
        return this.dataHora.compareTo(outro.getData());
    }
    
    public String getIntensidade() {
    	return this.intensidade;
    }
    
    public int getDuracaoMin() {
    	return this.duracaoMin;
    }
    
    public int getDistancia() {
    	return this.distancia;
    }
    
    public String getIdUsuario() {
    	return this.idUsuario;
    }
    
    public void adicionaLike(String idUsuario) {
    	likesUsuarios.add(idUsuario);
    }
    
    public void adicionaComentario(Usuario usuario, String comentario) {
    	comentarios.put(usuario, comentario);
    }
    
    private String listarComentarios() {
    	Set<Usuario> keys = comentarios.keySet();
    	String comentarios = "";
    	for(Usuario u : keys) {
    		comentarios += "- " + u.getId() + " " + u.getNome() + ": " + this.comentarios.get(u) + "\n";
    	}
    	return comentarios;
    }
	
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		return "[" + idCheckin + "] " + dataHora.format(formatter) + " - " + "[" + idUsuario + "] " + 
				nomeUsuario + " - " +
				atividade + " - " +
				duracaoMin + "min" + 
				(intensidade.isEmpty() ?  "" : " - INTENSIDADE: " + intensidade) + 
				" - " + calorias + "kcal" + 
				"\nlikes: " + likesUsuarios.size() +
				"\nComentários: \n" + listarComentarios();
	}
}
