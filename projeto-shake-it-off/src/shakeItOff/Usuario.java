package shakeItOff;

import java.util.Objects;
import java.util.Comparator;

public class Usuario {
	
	private String nome;
	private String email;
	private String senha;
	private String bio;
	private String id;
	private double pontuacao;
	
	public Usuario(String nome, String email, String senha, String bio) {
		this.nome = nome;
		this.email = email;
		this.senha = senha;
		this.bio = bio;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Usuario other = (Usuario) obj;
		return Objects.equals(id, other.id);
	}


	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getSenha() {
		return this.senha;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setBio(String bio) {
		this.bio = bio;
	}
	
	public String getEmail() {
		return this.email;
	}

	public double getPontuacao() {
		return pontuacao;
	}

	public void setPontuacao(double pontuacao) {
		this.pontuacao = pontuacao;
	}

	@Override
	public String toString() {
		return "[" + this.id + "] " + this.nome + " (" + this.email + ") " + this.bio;
	}

	public static class ComparadorPorNome implements Comparator<Usuario> {
		@Override
		public int compare(Usuario usr1, Usuario usr2) {
			return usr1.getNome().compareTo(usr2.getNome());
		}
	}
	
	public static class ComparadorPorPontuacao implements Comparator<Usuario> {
		@Override
		public int compare(Usuario usr1, Usuario usr2) {
			return Double.compare(usr2.getPontuacao(),usr1.getPontuacao());
		}
		
	}
	
	
}
