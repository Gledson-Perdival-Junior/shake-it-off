package shakeItOff;

import java.time.LocalDate;

public class ShakeItOffCLI {
	public static void main(String[] args) {
		ShakeItOffFachada fachada = new ShakeItOffFachada();	
		
		// registrarUsuario
		System.out.println(fachada.registrarUsuario("Philco", "philco@gmail.com", "philco123","10 do casarão")); // USR1
		System.out.println(fachada.registrarUsuario("Nederland", "Ned@gmail.com", "12345","Grande Guerreiro")); // senha abaixo de 6 digitos
		System.out.println(fachada.registrarUsuario("Philco2", "philco@gmail.com", "654321","Camisa 10")); // email ja cadastrado
		System.out.println(fachada.registrarUsuario("Bruno", "bruno@gmail.com", "bruno123","brunão")); // USR2
		System.out.println(fachada.registrarUsuario("Adão", "Adão@gmail.com", "Adão123","grande adão")); // USR3
		
		//editarPerfil
		System.out.println(fachada.editarPerfil("USR1", "philco123", "Gledson", "philco@gmail.com", "11 do casarão")); // email ja cadastrado
		System.out.println(fachada.editarPerfil("USR1", "philco123", "Gledson", "gledson@gmail.com", "11 do casarão")); // perfil atualizado
		try {
		System.out.println(fachada.editarPerfil("USR1", "12345678", "Gledson", "MrBet@gmail.com", "11 do casarão")); // Erro : Falha na autenticação
		} catch (IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
		System.out.println(fachada.editarPerfil("", "", "Gledson", "MrBet@gmail.com", "11 do casarão")); // Erro : Entrada invalida
		} catch (IllegalArgumentException exp) {
			System.out.println(exp);
		}
		
		
		//listarUsuarios
		System.out.println(fachada.listarUsuarios("USR1", "philco123")); // lista em ordem alfabética de nomes, Adão Bruno Gledson
		
		//criarDesafi
		String desafio1 = fachada.criarDesafio("USR1", "philco123", "Desafio 1", "desacricao desafio", LocalDate.of(2025, 9, 1), LocalDate.of(2025, 9, 30), 30, "TEMPO" );// DSF1
		System.out.println(desafio1);
		String desafio2 = fachada.criarDesafio("USR1", "philco123", "Desafio 2", "desacricao desafio", LocalDate.of(2025, 9, 2), LocalDate.of(2025, 9, 30), 30, "TEMPO" );// DSF2
		System.out.println(desafio2);
		String desafio3 = fachada.criarDesafio("USR1", "philco123", "Desafio 3", "descricao desafio", LocalDate.of(2025, 9, 10), LocalDate.of(2025, 10, 20), 30, "TEMPO" );// DSF3, fora da data de hoje
		System.out.println(desafio3);
		try {
			System.out.println(fachada.criarDesafio("USR1", "senhaErrada", "Desafio 4", "descricao desafio", LocalDate.of(2025, 9, 10), LocalDate.of(2025, 10, 20), 30, "" ));//senha incorreta		
		} catch (IllegalArgumentException exp) {
			System.out.println(exp);
		}
		
		//ingressar no desafio
		System.out.println(fachada.ingressarNoDesafio("USR1", "philco123", desafio1));
		try {
			System.out.println(fachada.ingressarNoDesafio("USR1", "philco123", desafio2));
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		System.out.println(fachada.ingressarNoDesafio("USR3", "Adão123", desafio1));
		try {
			System.out.println(fachada.ingressarNoDesafio("USR1", "senhaErrada", desafio2)); //senha incorreta
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			System.out.println(fachada.ingressarNoDesafio("USR1", "philco123", desafio3)); //desafio fora da data
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		
		//registrarCheckin
		System.out.println("\n" + fachada.registrarCheckin("USR1", "philco123", desafio1, "24-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3)); //CHK1
		try {
			fachada.registrarCheckin("USR1", "senhaErrada", desafio1, "24-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3);//senha incorreta
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.registrarCheckin("", "", desafio1, "24-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3);//senha e usuario nulos
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.registrarCheckin(null, null, desafio1, "24-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3);//senha e usuario nulos
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		System.out.println(fachada.registrarCheckin("USR1", "philco123", desafio1,"24-09-2025 10:01:00", "corrida", 30, "", 0, 0));//intensidade, cal e dist nulos
		try {
			fachada.registrarCheckin("USR1", "philco123", desafio1, "20-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3);//sem ser do dia de hoje
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
//		System.out.println(sioa.registrarCheckin("USR1", "philco123", desafio2, LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 10)) , "corrida", 30, "alta", 100, 3));//fora da data
		System.out.println(fachada.registrarCheckin("USR1", "philco123", desafio2, "24-09-2025 10:05:00" , "corrida", 30, "", 0, 0));
		System.out.println(fachada.registrarCheckin("USR1", "philco123", desafio1, "24-09-2025 10:30:00" , "corrida", 30, "", 0, 0));
		System.out.println(fachada.registrarCheckin("USR1", "philco123", desafio2, "24-09-2025 09:50:00", "corrida", 30, "", 0, 0));
		
		
		//listar checkins do desafio
		System.out.println(fachada.listarCheckinsDoDesafio("USR1", "philco123", desafio1));
		try {
			fachada.listarCheckinsDoDesafio("USR1", "senhaErrada", desafio1);//senha incorreta
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		System.out.println(fachada.listarCheckinsDoDesafio("USR1", "philco123", desafio3));//desafio sem checkins registrados
		
		//listar checkins de um usuario
		System.out.println(fachada.listarCheckinsDoUsuario("USR1", "philco123", "USR1"));
		try {
			fachada.listarCheckinsDoUsuario("USR1", "senhaErrada", "USR1");//senha incorreta
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		System.out.println(fachada.listarCheckinsDoUsuario("USR1", "philco123", "USR10")); //usuario inexistente
		System.out.println(fachada.listarCheckinsDoUsuario("USR1", "philco123", "USR2")); //usuario nao participa de nenhum desafio
		System.out.println(fachada.listarCheckinsDoUsuario("USR1", "philco123", "USR3")); //usuario sem checkins registrados	
		
		//Finalizar Desafio
		System.out.println(fachada.finalizarDesafio("USR1", "philco123", "DSF1")); // Desafio Finalizado
		System.out.println(fachada.listarDesafios("USR1", "philco123")); // primeiro desafio (FINALIZADO)
		System.out.println(fachada.finalizarDesafio("USR3", "Adão123", "DSF2")); // Apenas o criador pode finalizar o desafio
		
		// Calcular Ranking
		System.out.println(fachada.calcularRankingDesafio("USR3", "Adão123", "DSF2")); //deve participar do desafio para calcular ranking
		System.out.println(fachada.calcularRankingDesafio("USR1", "philco123", "DSF1")); // desafio ja foi finalizado
		System.out.println(fachada.calcularRankingDesafio("USR1", "philco123", "DSF2")); // ranking calculado
		fachada.registrarUsuario("diego", "diego@gmail.com", "diego123", "diegao");
		fachada.ingressarNoDesafio("USR4", "diego123","DSF1");
		fachada.registrarCheckin("USR4", "diego123", "DSF1", "24-09-2025 10:10:00" , "corrida", 30, "alta", 100, 3);
		System.out.println(fachada.visualizarRankingDesafio("USR1", "philco123", "DSF1", 2)); // visualizar o ranking
		System.out.println(fachada.gerarRelatorioAtividades("USR1", "philco123", LocalDate.of(2025,9, 01), LocalDate.of(2025, 10, 20)));
		System.out.println(fachada.gerarRelatorioAtividades("USR2", "bruno123", LocalDate.of(2025,9, 01), LocalDate.of(2025, 10, 20)));//relatorio de atividades do usuario
	
		// Curtir Checkin
		fachada.curtirCheckin("USR1", "philco123", "DSF1", "CHK1");
		try {
			fachada.curtirCheckin("UsuarioInexistente", "philco123", "DSF1", "CHK1"); // usuario inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.curtirCheckin("USR1", "philco123", "DesafioInexistente", "CHK1"); // desafio inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.curtirCheckin("USR1", "philco123", "DSF1", "CheckinInexistente"); // checkin inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		fachada.curtirCheckin("USR3", "Adão123", "DSF1", "CHK1"); //segunda curtida (roda o programa normal, mas nao add a curtida)
		System.out.println(fachada.curtirCheckin("USR2", "bruno123", "DSF1", "CHK1")); // usuario nao esta no desafio

		System.out.println(fachada.listarCheckinsDoDesafio("USR1", "philco123", desafio1));
		
		// Comentar Checkin
		fachada.comentarCheckin("USR1", "philco123", "DSF1", "CHK1", "Bom trabalho!");
		try {
			fachada.comentarCheckin("UsuarioInexistente", "philco123", "DSF1", "CHK1", "Bom trabalho!"); // usuario inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.comentarCheckin("USR1", "philco123", "DesafioInexistente", "CHK1", "Bom trabalho!"); // desafio inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		try {
			fachada.comentarCheckin("USR1", "philco123", "DSF1", "CheckinInexistente", "Bom trabalho!"); // checkin inexistente
		} catch(IllegalArgumentException exp) {
			System.out.println(exp);
		}
		System.out.println(fachada.comentarCheckin("USR1", "philco123", "DSF1", "CHK1", "")); // comentario vazio
		fachada.comentarCheckin("USR3", "Adão123", "DSF1", "CHK1", "Excelente"); 
		fachada.comentarCheckin("USR3", "Adão123", "DSF1", "CHK1", "Excelente"); //segunda curtida (roda o programa normal, mas nao add a curtida)
		System.out.println(fachada.comentarCheckin("USR2", "bruno123", "DSF1", "CHK1", "Excelente")); // usuario nao esta no desafio

		System.out.println(fachada.listarCheckinsDoDesafio("USR1", "philco123", desafio1));
	}
}
