package shakeItOff;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioControllerTestes {
	private UsuarioController usuarioController;
	private DesafioController desafioController;
	
	
	@BeforeEach
	void preparaSistema() {
		usuarioController = new UsuarioController(); 
		desafioController = new DesafioController(usuarioController);
		usuarioController.registrarUsuario("Philco", "Philco@gmail.com", "123456", "Camisa 10 do Casarão");
		LocalDate inicio = LocalDate.of(2025,9,2);
		LocalDate fim = inicio.plusYears(2);
		desafioController.criarDesafio("USR1", "123456", "Fazer Gol", "Acertar a cobrança de falta e fazer o gol", inicio, fim, 3,"DISTÂNCIA");
		desafioController.ingressarNoDesafio("USR1", "123456", "DSF1");
	}
	
	//Testes dos metodo registarUsuario da US1
	@Test
	void testarRegistroDoUsuario() {
		assertEquals(usuarioController.registrarUsuario("Teste", "UsuarioTeste@email.com", "senha123", "usuario teste"), "USR2");
	}
	
	@Test
	void testarUsuarioToString() {
		assertEquals(usuarioController.getUsuario("USR1").toString(), "[USR1] Philco (Philco@gmail.com) Camisa 10 do Casarão");
	}
	
	@Test
	void testarRegistroDoUsuarioComEmailJaCadastrado() {
		assertEquals(usuarioController.registrarUsuario("Teste", "Philco@gmail.com", "senha123", "usuario teste"), "Email já cadastrado.");
	}

	@Test
	void testarRegistroDoUsuarioComEntradaDoNomeNula() {
		try {
			usuarioController.registrarUsuario(null, "UsuarioTeste@email.com", "senha123", "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDoEmailNula() {
		try {
			usuarioController.registrarUsuario("teste", null, "senha123", "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDaSenhaNula() {
		try {
			usuarioController.registrarUsuario("teste", "UsuarioTeste@email.com", null, "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDaBioNula() {
		try {
			usuarioController.registrarUsuario("teste", "UsuarioTeste@email.com", "senha123", null);
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDoNomeVazia() {
		try {
			usuarioController.registrarUsuario("", "UsuarioTeste@email.com", "senha123", "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDoEmailVazia() {
		try {
			usuarioController.registrarUsuario("teste", "", "senha123", "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDaSenhaVazia() {
		try {
			usuarioController.registrarUsuario("teste", "UsuarioTeste@email.com", "", "usuario teste");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComEntradaDaBioVazia() {
		try {
			usuarioController.registrarUsuario("teste", "UsuarioTeste@email.com", "senha123", "");
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarRegistroDoUsuarioComSenhaMenorDoQueSeisDigitos() {
		assertEquals(usuarioController.registrarUsuario("Teste", "UsuarioTeste@email.com", "senha", "usuario teste"), "Senha Inválida (Mínimo 6 caracteres)");
	}
	
	
	//Testes do metodo editarPerfil da US2
	@Test
	void testarEditarPerfil() {
		assertEquals(usuarioController.editarPerfil("USR1", "123456", "Philco 2.0", "Philco2.0@gmail.com", "camisa 10 do casarão"), "Perfil atualizado");
	}
	
	@Test
	void testarEditarPerfilSenhaErrada() { 
		try{
			usuarioController.editarPerfil("USR1", "125556", "Philco 2.0", "Philco2.0@gmail.com", "camisa 10 do casarão");
		}
		catch(IllegalArgumentException iae) {}
	}
	
	@Test
	void testarEditarPerfilComEntradaNula() {
		try {
			usuarioController.editarPerfil("USR1", "123456", "Philco 2.0", "Philco2.0@gmail.com", null);			
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarEditarPerfilComEntradaVazia() {
		try {
			usuarioController.editarPerfil("USR1", "123456", "Philco 2.0", "Philco2.0@gmail.com", "");			
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarEditarPerfilQuandoUsuarioNaoExistir() {
		try {
			usuarioController.editarPerfil("USR99", "123456", "Philco 2.0", "Philco2.0@gmail.com", "perfil novo");			
		}catch (IllegalArgumentException iae) {}
	}
	
	@Test
	void testarEditarPerfilQuandoEmailJaExistir() {
		assertEquals(usuarioController.editarPerfil("USR1", "123456", "Philco 2.0", "Philco@gmail.com", "nova bio"), "Não foi possível atualizar o perfil: email já cadastrado.");	
	}
	
	//Testes do metodo listarUsuarios (US3)
	@Test
	void testarListarUsuarios() {
		usuarioController.registrarUsuario("Gledson", "gledson@teste.com", "123456", "bio de teste");
		assertEquals(usuarioController.listarUsuarios("USR1", "123456"), "[USR2] Gledson (gledson@teste.com) bio de teste\n[USR1] Philco (Philco@gmail.com) Camisa 10 do Casarão\n");
	}
	
	@Test
	void testarListarUsuariosSenhaErrada() { 
		try{
			usuarioController.listarUsuarios("USR1", "123455");
		}
		catch(IllegalArgumentException iae) {}
	}
	

}
