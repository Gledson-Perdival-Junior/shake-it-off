package shakeItOff;

import easyaccept.EasyAccept;
import java.time.LocalDate;

public class ShakeItOffFachada {
	private UsuarioController usuarioController;
	private DesafioController desafioController;
	
	public ShakeItOffFachada() {
		usuarioController = new UsuarioController();
		desafioController = new DesafioController(usuarioController);
	}
	
	// Gestão de Usuários
	public String registrarUsuario(String nome, String email, String senha, String bio) {
		return usuarioController.registrarUsuario(nome, email, senha, bio);
	}
	
	public String editarPerfil(String idUsuario, String senha, String novoNome, String novoEmail, String novaBio) {
		return usuarioController.editarPerfil(idUsuario, senha, novoNome, novoEmail, novaBio);
	}
	
	public String listarUsuarios(String idUsuario, String senha) {
		return usuarioController.listarUsuarios(idUsuario, senha);
	}
	
	// Gestão de Desafios
	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio, LocalDate fim, int metaDiariaMin, String estrategiaPontuacao) {
		return desafioController.criarDesafio(idUsuario, senha, titulo, descricao, inicio, fim, metaDiariaMin, estrategiaPontuacao);
	}
	
	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioController.ingressarNoDesafio(idUsuario, senha, idDesafio);
	}
	
	public String listarDesafios(String idUsuario, String senha) {
		return desafioController.listarDesafios(idUsuario, senha);
	}
	
	public String listarDesafiosAtivos(String idUsuario, String senha) {
		return desafioController.listarDesafiosAtivos(idUsuario, senha);
	}
	
	// Registro de Check-ins
	public String registrarCheckin(String idUsuario, String senha, String idDesafio, String dataHora, String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
		return desafioController.registrarCheckin(idUsuario, senha, idDesafio, dataHora, atividade, duracaoMin, intensidade, calorias, distancia);
	}
	
	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio){
		return desafioController.listarCheckinsDoDesafio(idUsuario, senha, idDesafio);
	}
	
	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		return desafioController.listarCheckinsDoUsuario(idUsuario, senha, idUsuarioList);
	}
	
	// Ranking e Relatórios
	public String finalizarDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioController.finalizarDesafio(idUsuario, senha, idDesafio);
	}
	
	public String calcularRankingDesafio(String idUsuario, String senha, String idDesafio) {
		return desafioController.calcularRankingDesafio(idUsuario, senha, idDesafio);
	}
	
	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {
		return desafioController.visualizarRankingDesafio(idUsuario, senha, idDesafio, topN);
	}
	
	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
		return desafioController.gerarRelatorioAtividades(idUsuario, senha, inicio, fim);
	}
	
	// Interações Sociais
	public String curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {
		return desafioController.curtirCheckin(idUsuario, senha, idDesafio, idCheckin);
	}
	
	public String comentarCheckin(String idUsuario,String senha,String idDesafio,String idCheckin, String comentario) {
		return desafioController.comentarCheckin(idUsuario, senha, idDesafio, idCheckin, comentario);
	}
	
	public static void main(String[] args) {
		args = new String[] {"shakeItOff.ShakeItOffFachada",
				"testes_aceitacao/use_test_case_registrarUsuario.txt",
				"testes_aceitacao/use_test_case_editarPerfil.txt",
				"testes_aceitacao/use_test_case_listarUsuarios.txt",
				"testes_aceitacao/use_test_case_criarDesafio.txt",
				"testes_aceitacao/use_test_case_ingressarNoDesafio.txt",
				"testes_aceitacao/use_test_case_listarDesafios.txt",
				"testes_aceitacao/use_test_case_registrarCheckin.txt",
				"testes_aceitacao/use_test_case_listarCheckinsDoDesafio.txt",
				"testes_aceitacao/use_test_case_listarCheckinsDoUsuario.txt",
				"testes_aceitacao/use_test_case_finalizarDesafio.txt",
				"testes_aceitacao/use_test_case_calcularRankingDesafio.txt",
				"testes_aceitacao/use_test_case_visualizarRankingDesafio.txt",
				"testes_aceitacao/use_test_case_gerarRelatorioAtividades.txt",
				"testes_aceitacao/use_test_case_curtirCheckin.txt",
				"testes_aceitacao/use_test_case_comentarCheckin.txt"};
		EasyAccept.main(args); 
	}
}
