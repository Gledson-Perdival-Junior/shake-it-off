
package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DesafioControllerTestesI {
	private UsuarioController usuarioController;
	private DesafioController desafioController;
	private String hoje;
	
	@BeforeEach
	void preparaSistema() {
		usuarioController = new UsuarioController(); 
		desafioController = new DesafioController(usuarioController);
		usuarioController.registrarUsuario("Philco", "Philco@gmail.com", "123456", "Camisa 10 do Casarão");
		LocalDate inicio = LocalDate.of(2025,9,2);
		LocalDate fim = inicio.plusYears(2);
		desafioController.criarDesafio("USR1", "123456", "Fazer Gol", "Acertar a cobrança de falta e fazer o gol", inicio, fim, 3,"DISTÂNCIA");
		desafioController.ingressarNoDesafio("USR1", "123456", "DSF1");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		hoje = LocalDate.now().format(formatter);
	}
	
	// Testes do Método registrarCheckin (US7)
	@Test
	void testarFalhaNaAutenticacaoDeRegistrarCheckIn() {
		String hora = hoje + " 10:05:00";
		try {
			desafioController.registrarCheckin("USR1", "2467532", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistrarCheckinEmDesafioInexistente() {
		String hora = hoje + " 10:05:00";
		try {
			desafioController.registrarCheckin("USR1", "123456", "DSF8", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistrarCheckInForaDoIntervaloDeTempoDoDesafio() {
		String hora = "24-09-2028 08:00:00";
		try {
			desafioController.registrarCheckin("USR1", "123456", "DSF1", hora,"Academia", 60,"ALTA", 80, 4000);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistrarCheckInSemSerNoDiaAtual() {
		String hora = "08-09-2025 10:05:00";
		try {
			desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		} catch (IllegalArgumentException iea) {}
	}
	
	@Test
	void testarQuandoUsuarioNaoEstaNoDesafioEQuerRegistrarCheckIn() {
		usuarioController.registrarUsuario("Hugo", "Hugo@gmail.com", "hugo123", "hugoteste");
		String hora = hoje + " 10:05:00";
		try {
			desafioController.registrarCheckin("USR2", "hugo123", "DSF1", hora,"Academia", 60,"ALTA", 80, 4000);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoCheckIn() {
		String hora = hoje + " 10:05:00";
		assertEquals(desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4), "CHK1");
	}
	
	//Testes do método listarCheckinsDoDesafio (US8)
	@Test
	void testarFalhaNaAutenticacaoDeListarChekinsDoDesafio() {
		try {
			desafioController.listarCheckinsDoDesafio("USR1", "12345678", "DSF1");
		} catch (IllegalArgumentException iea) {}
	}
	
	@Test
	void testarListarCheckInDeUmDesafioInexistente() {
		try {
			desafioController.listarCheckinsDoDesafio("USR1", "123456", "DSF2");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarQuandoAListaDeCheckInEstaVazia() {
		assertEquals(desafioController.listarCheckinsDoDesafio("USR1", "123456", "DSF1"),"Ainda não houve registro de check-in.");
	}
	
	@Test
	void testarSaidaOrdenadaDosCheckIns() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String hora = hoje + " 09:10:00";		
		String hora2 = hoje + " 10:11:00";		
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora2, "Cabecear a Bola", 1, "BAIXA", 10, 3);
		
		assertEquals(desafioController.listarCheckinsDoDesafio("USR1", "123456", "DSF1"),"[CHK1] "+ LocalDate.now().format(formatter)+" 09:10:00 - [USR1] Philco - Fazer Gol - 2min - INTENSIDADE: BAIXA - 20kcal\nlikes: 0\nComentários: \n\n"
				+ "[CHK2] "+ LocalDate.now().format(formatter)+" 10:11:00 - [USR1] Philco - Cabecear a Bola - 1min - INTENSIDADE: BAIXA - 10kcal\nlikes: 0\nComentários: \n\n");
	}
	
	//Testes do Método listarCheckinsDoUsuario (US9)
	@Test
	void testarFalhaNaAutenticacaoDeListarCheckinsDoUsuario() {
		try {
			desafioController.listarCheckinsDoUsuario("USR1","89789665", "USR1");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarListarCheckinsDeUsuarioInexistente() {
		try {
			desafioController.listarCheckinsDoUsuario("USR1","123456", "USR2");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarListarCheckinsDeUsuarioQueNaoEstaEmUmDesafio() {
		usuarioController.registrarUsuario("Diego", "diego@gmail.com", "diego123", "diegão");
		assertEquals(desafioController.listarCheckinsDoUsuario("USR1","123456", "USR2"),"Usuário não participa de nenhum desafio.");
	}
	
	@Test
	void testarListarCheckinsDeUsuarioQueNaoRegistrouCheckins() {
		assertEquals(desafioController.listarCheckinsDoUsuario("USR1","123456", "USR1"),"Ainda não houve registro de check-in.");
	}
	
	@Test
	void testarSaidaOrdenadaDosCheckins() {//teste incompleto, necesita ajuste do registrar checkin
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String hora = hoje + " 09:10:00";		
		String hora2 = hoje + " 10:11:00";		
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora2, "Cabecear a Bola", 1, "BAIXA", 10, 3);
		
		assertEquals(desafioController.listarCheckinsDoUsuario("USR1", "123456", "USR1"),"[CHK1] "+ LocalDate.now().format(formatter)+ " 09:10:00 - [USR1] Philco - Fazer Gol - 2min - INTENSIDADE: BAIXA - 20kcal\nlikes: 0\nComentários: \n\nDesafio: Fazer Gol\n"
				+ "[CHK2] "+ LocalDate.now().format(formatter)+ " 10:11:00 - [USR1] Philco - Cabecear a Bola - 1min - INTENSIDADE: BAIXA - 10kcal\nlikes: 0\nComentários: \n\nDesafio: Fazer Gol\n");
	}
	
	//Testes do Método finalizarDesafio (US10)
	@Test
	void testarFinalizarDesafio() {
		assertEquals(desafioController.finalizarDesafio("USR1", "123456", "DSF1"), "Desafio finalizado.");
	}
	
	@Test
	void testarFinalizarDesafioSemSerOCriador() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "fazendo teste");
		desafioController.ingressarNoDesafio("USR2", "123456", "DSF1");
		assertEquals(desafioController.finalizarDesafio("USR2", "123456", "DSF1"), "Apenas o criador pode finalizar o desafio.");
	}
	
	@Test
	void testarFinalizarDesafioComDataAnteriorAoInicio() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "fazendo teste");
		LocalDate inicio = LocalDate.of(2028,10,2);
		LocalDate fim = inicio.plusYears(2);
		desafioController.criarDesafio("USR2", "123456", "desafio teste", "descrição", inicio, fim, 5, "TEMPO");
		assertEquals(desafioController.finalizarDesafio("USR2", "123456", "DSF2"), "Não é possível finalizar o desafio nesse momento.");
	}
	
	@Test
	void testarFinalizarDesafioComDataPosteriorAoFim() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "fazendo teste");
		LocalDate inicio = LocalDate.of(2025,9,2);
		LocalDate fim = LocalDate.of(2025, 9, 20);
		desafioController.criarDesafio("USR2", "123456", "desafio teste", "descrição", inicio, fim, 5, "TEMPO");
		assertEquals(desafioController.finalizarDesafio("USR2", "123456", "DSF2"), "Não é possível finalizar o desafio nesse momento.");
	}
	
	@Test
	void testarFinalizarDesafioComEntradaDesafioNula() {
		try {
			desafioController.finalizarDesafio("USR1", "123456", null);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFinalizarDesafioComEntradaDesafioVazia() {
		try {
			desafioController.finalizarDesafio("USR1", "123456", "");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFinalizarDesafioComEntradaUsuarioNula() {
		try {
			desafioController.finalizarDesafio(null, "123456", "DSF1");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFinalizarDesafioComEntradaUsuarioVazia() {
		try {
			desafioController.finalizarDesafio("", "123456", "DSF1");
		} catch (IllegalArgumentException iae) {}
	}
	
	// Testes do Método CalcularRanking (US11)
	
	@Test
	void testarCalculaRanking() {
		assertEquals(desafioController.calcularRankingDesafio("USR1", "123456", "DSF1"), "Ranking calculado.");
	}
	
	@Test
	void testarCalculaRankingSemSerParticipante() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "fazendo teste");
		assertEquals(desafioController.calcularRankingDesafio("USR2", "123456", "DSF1"), "Deve participar do desafio para calcular ranking.");
	}
	
	@Test
	void testarCalculaRankingDeDesafioFinalizado() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "fazendo teste");
		LocalDate inicio = LocalDate.of(2025,9,2);
		LocalDate fim = LocalDate.of(2028, 9, 2);
		desafioController.criarDesafio("USR2", "123456", "desafio teste", "descrição", inicio, fim, 5, "TEMPO");
		desafioController.ingressarNoDesafio("USR2", "123456", "DSF2");
		desafioController.finalizarDesafio("USR2", "123456", "DSF2");
		assertEquals(desafioController.calcularRankingDesafio("USR2", "123456", "DSF2"), "Desafio ja foi finalizado.");
	}
	
	@Test
	void testarCalcularRankingComEntradaDesafioNula() {
		try {
			desafioController.calcularRankingDesafio("USR1", "123456", null);
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarCalcularRankingComEntradaDesafioVazia() {
		try {
			desafioController.calcularRankingDesafio("USR1", "123456", "");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarCalcularRankingComEntradaUsuarioNula() {
		try {
			desafioController.calcularRankingDesafio(null, "123456", "DSF1");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarCalcularRankingComEntradaUsuarioVazia() {
		try {
			desafioController.calcularRankingDesafio("", "123456", "DSF1");
		} catch (IllegalArgumentException iae) {}
	}
	
	
	// Testes do Método curtirCheckin (US14)
	
	@Test
	void testarFalhaNaAutenticacaoDeCurtirCheckin() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		try {
			desafioController.curtirCheckin("USR1","ghgygutfty","DSF1","CHK1");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFalhaNaAutenticacaoDeCurtirCheckinComDesafioInexistente() { 
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		try {
			desafioController.curtirCheckin("USR1","123456","DSF3","CHK1");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFalhaNaAutenticacaoDeCurtirCheckinComCheckinInexistente() { 
		try {
			desafioController.curtirCheckin("USR1","123456","DSF1","CHK20");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarCurtirCheckinSemParticiparDoDesafio() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		usuarioController.registrarUsuario("Daniel", "Daniel@gmail.com", "123dani", "daniel");
		assertEquals(desafioController.curtirCheckin("USR2","123dani","DSF1","CHK1"), "Deve participar do desafio para curtir check in dele.");
	}
	
	@Test
	void testarCurtidaComSucesso() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		assertEquals(desafioController.curtirCheckin("USR1","123456","DSF1","CHK1"), null);
	}
	
	@Test
	void testarSaidaDasCurtidas() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String hora = hoje + " 09:10:00";		
		String hora2 = hoje + " 10:11:00";
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora2, "Cabecear a Bola", 1, "BAIXA", 10, 3);
		
		desafioController.curtirCheckin("USR1","123456","DSF1","CHK1");
		assertEquals(desafioController.listarCheckinsDoDesafio("USR1", "123456", "DSF1"),"[CHK1] "+ LocalDate.now().format(formatter)+ " 09:10:00 - [USR1] Philco - Fazer Gol - 2min - INTENSIDADE: BAIXA - 20kcal\nlikes: 1\nComentários: \n\n"
				+ "[CHK2] "+ LocalDate.now().format(formatter)+ " 10:11:00 - [USR1] Philco - Cabecear a Bola - 1min - INTENSIDADE: BAIXA - 10kcal\nlikes: 0\nComentários: \n\n");
	}
	
	//Testes do método comentarCheckin (US15)
	@Test
	void testarFalhaNaAutenticacaoDeComentarCheckin() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		try {
			desafioController.comentarCheckin("USR1","ghgygutfty","DSF1","CHK1", "comentario");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFalhaNaAutenticacaoDeComentarCheckinComDesafioInexistente() { 
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		try {
			desafioController.comentarCheckin("USR1","123456","DSF3","CHK1","Comentário");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarFalhaNaAutenticacaoDeComentarCheckinComCheckinInexistente() { 
		try {
			desafioController.comentarCheckin("USR1","123456","DSF1","CHK20","Comentario");
		} catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarComentarCheckinSemParticiparDoDesafio() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		usuarioController.registrarUsuario("Daniel", "Daniel@gmail.com", "123dani", "daniel");
		assertEquals(desafioController.comentarCheckin("USR2","123dani","DSF1","CHK1","Comentario"), "Deve participar do desafio para comentar check in dele.");
	}
	
	@Test
	void testarComentarCheckinComComentarioVazio() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		assertEquals(desafioController.comentarCheckin("USR1","123456","DSF1","CHK1",""), "Comentário não pode ser vazio.");
	}
	
	@Test
	void testarComentarCheckInComSucesso() {
		desafioController.registrarCheckin("USR1", "123456","DSF1", hoje + " 10:10:00","corrida", 30, "alta", 100, 3);
		assertEquals(desafioController.comentarCheckin("USR1","123456","DSF1","CHK1","Comentando"), null);
	}
	
	@Test
	void testarSaidaDoComentario() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String hora = hoje + " 09:10:00";		
		String hora2 = hoje + " 10:11:00";
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora, "Fazer Gol", 2, "BAIXA", 20, 4);
		desafioController.registrarCheckin("USR1", "123456", "DSF1", hora2, "Cabecear a Bola", 1, "BAIXA", 10, 3);
		
		desafioController.comentarCheckin("USR1","123456","DSF1","CHK1","Golaço");
		assertEquals(desafioController.listarCheckinsDoDesafio("USR1", "123456", "DSF1"),"[CHK1] "+ LocalDate.now().format(formatter)+" 09:10:00 - [USR1] Philco - Fazer Gol - 2min - INTENSIDADE: BAIXA - 20kcal\nlikes: 0\nComentários: \n- USR1 Philco: Golaço\n\n"
				+ "[CHK2] "+ LocalDate.now().format(formatter)+ " 10:11:00 - [USR1] Philco - Cabecear a Bola - 1min - INTENSIDADE: BAIXA - 10kcal\nlikes: 0\nComentários: \n\n");
		
	}	
}