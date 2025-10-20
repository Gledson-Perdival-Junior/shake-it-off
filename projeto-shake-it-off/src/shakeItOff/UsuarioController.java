package shakeItOff;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

public class UsuarioController {
	private HashMap<String,Usuario> usuarios;
	private int nextUsuarioId;
	
	public UsuarioController() {
		this.usuarios = new HashMap<>();
		this.nextUsuarioId = 1;
	}
	
	public void verificaAutenticacao(String idUsuario, String senha) {
		Usuario usuario = this.usuarios.get(idUsuario);
		if (idUsuario == null || senha == null || idUsuario.equals("") || senha.equals("")) {
			throw new IllegalArgumentException("Falha na autenticacao.");
		} else 	if(usuario == null) {
			throw new IllegalArgumentException("Falha na autenticacao.");
		} else if (!usuario.getSenha().equals(senha)) {
			throw new IllegalArgumentException("Falha na autenticacao.");
		}
	}
	
	public String registrarUsuario(String nome, String email, String senha, String bio) {
		if (nome == null || email == null || senha == null || bio == null) {
			throw new IllegalArgumentException("Entrada Nula");
		}
		if ("".equals(nome.trim()) || "".equals(email.trim()) || "".equals(senha.trim()) || "".equals(bio.trim())) {
			throw new IllegalArgumentException("Entrada Inválida");
		}
		if (senha.length() < 6) {
			return "Senha Inválida (Mínimo 6 caracteres)";
		}
		
		Usuario usu = new Usuario(nome, email, senha, bio);
		for (Usuario u: this.usuarios.values()) {
			if (u.getEmail().equals(email)) {
				return "Email já cadastrado.";
			}
		}
	
		String id = "USR" + this.nextUsuarioId;
		this.nextUsuarioId++;
		usu.setId(id);
		this.usuarios.put(id, usu);
		return id;
	}
	
	public String editarPerfil(String idUsuario, String senha, String novoNome, String novoEmail, String novaBio) {
		if (idUsuario == null || senha == null || novoNome == null || novoEmail == null || novaBio == null) {
			throw new IllegalArgumentException("Entrada Nula");
		}
		
		if ("".equals(idUsuario.trim()) || "".equals(senha.trim()) || "".equals(novoNome.trim()) || "".equals(novoEmail.trim()) || "".equals(novaBio.trim())) {
			throw new IllegalArgumentException("Entrada Inválida");
		}
		
		if (!this.usuarios.containsKey(idUsuario)) {
			throw new IllegalArgumentException("Usuário não existe");
		}
		
		if (senha.length() < 6) {
			return "Senha Inválida (Mínimo 6 caracteres)";
		}
		
		//metodo verifica senha e usuario
		verificaAutenticacao(idUsuario, senha);
		
		Usuario usuario = this.usuarios.get(idUsuario);
		for (Usuario usu: this.usuarios.values()) {
			if (usu.getEmail().equals(novoEmail)) {
				return "Não foi possível atualizar o perfil: email já cadastrado.";
			}
		}
		usuario.setNome(novoNome);
		usuario.setEmail(novoEmail);
		usuario.setBio(novaBio);
		return "Perfil atualizado";
	}
	
	public String listarUsuarios(String idUsuario, String senha) {
		if (idUsuario == null || senha == null) {
			throw new IllegalArgumentException("Entrada Nula");
		}
		if ("".equals(idUsuario.trim()) || "".equals(senha.trim())) {
			throw new IllegalArgumentException("Entrada Inválida");
		}
		
		if (!this.usuarios.containsKey(idUsuario)) {
			throw new IllegalArgumentException("Usuário não existe");
		}

		//metodo verifica senha e usuario
		verificaAutenticacao(idUsuario, senha);

		//TODO: implementar comparable para ordenar os nomes
		String out = "";
		ArrayList<Usuario> users = new ArrayList<>();
		for (Usuario usr: this.usuarios.values()) {
			users.add(usr);
		}
		Collections.sort(users, new Usuario.ComparadorPorNome());;
		for (Usuario usu: this.usuarios.values()) {
			out += usu.toString() + "\n";
		}
		return out;
	}
	
	public HashMap<String,Usuario> getUsuarios(){
		return usuarios;
	}

	public Usuario getUsuario(String idUsuario) {
		return usuarios.get(idUsuario);
	}
}
