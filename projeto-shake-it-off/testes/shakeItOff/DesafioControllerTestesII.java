package shakeItOff;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DesafioControllerTestesII {

    private DesafioController desafioController;
    private UsuarioController usuarioController;
    private String idUsuarioCriador;
    private String senhaCriador;
    private String idDesafio;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    
    @BeforeEach
    void preparaSistema() {
        usuarioController = new UsuarioController();
        desafioController = new DesafioController(usuarioController);
        senhaCriador = "senha123";
        dataInicio = LocalDate.of(2025, 9, 1);
        dataFim = LocalDate.now().plusYears(1);
        idUsuarioCriador = usuarioController.registrarUsuario("João Silva", "joao.silva@email.com", senhaCriador, "Bio do João");
        idDesafio = desafioController.criarDesafio(idUsuarioCriador, senhaCriador, "Maratona de Leitura", "Leia 10 livros em 30 dias",
        		dataInicio, dataFim, 30, "FREQUENCIA");
    }

    @Test
    void testCriarDesafioComSucesso() {
        assertNotNull(idDesafio);
        assertTrue(idDesafio.startsWith("DSF"));
    }

    @Test
    void testCriarDesafioComMetaDiariaZero() {
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.criarDesafio(idUsuarioCriador, senhaCriador, "Maratona de Leitura", "Leia 10 livros em 30 dias",
                    LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 31), 0, "FREQUENCIA");
        });

        String mensagemEsperada = "Meta diaria nao pode ser menor do que zero";
        
        assertEquals(excecao.getMessage(), mensagemEsperada);
    }

    @Test
    void testCriarDesafioComMetaDiariaNegativa() {
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.criarDesafio(idUsuarioCriador, senhaCriador, "Maratona de Leitura", "Leia 10 livros em 30 dias",
                    LocalDate.of(2025, 1, 1), LocalDate.of(2025, 1, 31), -10, "FREQUENCIA");
        });

        String mensagemEsperada = "Meta diaria nao pode ser menor do que zero";
        
        assertEquals(excecao.getMessage(), mensagemEsperada);
    }

    @Test
    void testCriarDesafioComDataFimAnteriorADataInicio() {
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.criarDesafio(idUsuarioCriador, senhaCriador, "Maratona de Leitura", "Leia 10 livros em 30 dias",
                    LocalDate.of(2025, 2, 1), LocalDate.of(2025, 1, 31), 30, "FREQUENCIA");
        });

        String mensagemEsperada = "O tempo final tem que ser maior do que o inicio";

        assertEquals(excecao.getMessage(), mensagemEsperada);
    }

    @Test
    void testIngressarNoDesafioComSucesso() {
        String idNovoUsuario = usuarioController.registrarUsuario("Maria Souza", "maria.souza@email.com", "senha456", "Bio da Maria");
        String resultado = desafioController.ingressarNoDesafio(idNovoUsuario, "senha456", idDesafio);
        assertEquals("Você está participando!", resultado);
    }

    @Test
    void testIngressarNoDesafioJaInscrito() {
        String idNovoUsuario = usuarioController.registrarUsuario("Maria Souza", "maria.souza@email.com", "senha456", "Bio da Maria");
        desafioController.ingressarNoDesafio(idNovoUsuario, "senha456", idDesafio);

        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.ingressarNoDesafio(idNovoUsuario, "senha456", idDesafio);
        });

        assertEquals(excecao.getMessage(), "O usuario ja esta cadastrado no desafio");
    }

    @Test
    void testIngressarNoDesafioInexistente() {
        String idNovoUsuario = usuarioController.registrarUsuario("Maria Souza", "maria.souza@email.com", "senha456", "Bio da Maria");

        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.ingressarNoDesafio(idNovoUsuario, "senha456", "DSF999");
        });

        assertEquals(excecao.getMessage(), "O desafio não existe");
    }

    @Test
    void testListarDesafiosComDesafiosExistentes() {
        String resultado = desafioController.listarDesafios(idUsuarioCriador, senhaCriador);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        String mensagemEsperada = " [DSF1] Maratona de Leitura  (" + dataInicio.format(formatter) + " a " + dataFim.format(formatter) +
				  "), criado por: João Silva\n" +
                "Leia 10 livros em 30 dias\n" +
                "Meta diária mínima: 30min; Pontuação por: FREQUENCIA\n" +
                "0\n";
                                  
        assertEquals(mensagemEsperada, resultado);
    }
    
    @Test
    void testListarDesafiosSemDesafiosExistentes() {
        DesafioController desafioControllerSemDesafios = new DesafioController(usuarioController);
        String resultado = desafioControllerSemDesafios.listarDesafios(idUsuarioCriador, senhaCriador);
        assertEquals("", resultado);
    }
    
    @Test
    void testListarDesafiosAtivosComDesafiosExistentes() {
        String resultado = desafioController.listarDesafiosAtivos(idUsuarioCriador, senhaCriador);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        
        String mensagemEsperada = " [DSF1] Maratona de Leitura  (" + dataInicio.format(formatter) + " a " + dataFim.format(formatter) +
        						  "), criado por: João Silva\n" +
                                  "Leia 10 livros em 30 dias\n" +
                                  "Meta diária mínima: 30min; Pontuação por: FREQUENCIA\n" +
                                  "0\n";
                                  
        assertEquals(mensagemEsperada, resultado);
    }
    
    @Test
    void testListarDesafiosAtivosSemDesafiosExistentes() {
        DesafioController desafioControllerSemDesafios = new DesafioController(usuarioController);
        String resultado = desafioControllerSemDesafios.listarDesafiosAtivos(idUsuarioCriador, senhaCriador);
        assertEquals("", resultado);
    }
    
    @Test
    void testVisualizarRankingDesafioComSucesso() {
        String idNovoUsuario1 = usuarioController.registrarUsuario("Maria Souza", "maria.souza@email.com", "senha456", "Bio da Maria");
        String idNovoUsuario2 = usuarioController.registrarUsuario("Pedro Alves", "pedro.alves@email.com", "senha789", "Bio do Pedro");

        desafioController.ingressarNoDesafio(idUsuarioCriador, senhaCriador, idDesafio);
        desafioController.ingressarNoDesafio(idNovoUsuario1, "senha456", idDesafio);
        desafioController.ingressarNoDesafio(idNovoUsuario2, "senha789", idDesafio);

        // Assumindo que o dia atual está dentro do período do desafio (2025-01-01 a 2025-01-31).
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String hoje = LocalDate.now().format(formatter);
        String dataHoraStr = hoje + " 10:00:00";
        String dataHoraStr2 = hoje + " 11:00:00";
        String dataHoraStr3 = hoje + " 12:00:00";
        
        // Registrando check-ins com diferentes pontuações (assumindo a estratégia "FREQUENCIA").
        desafioController.registrarCheckin(idUsuarioCriador, senhaCriador, idDesafio, dataHoraStr, "Corrida", 60, "ALTA", 500, 10);
        desafioController.registrarCheckin(idNovoUsuario1, "senha456", idDesafio, dataHoraStr2, "Caminhada", 40, "MODERADA", 200, 5);
        desafioController.registrarCheckin(idNovoUsuario2, "senha789", idDesafio, dataHoraStr3, "Treino de Força", 30, "BAIXA", 150, 0);

        String ranking = desafioController.visualizarRankingDesafio(idUsuarioCriador, senhaCriador, idDesafio, 3);
        assertNotNull(ranking);
        assertTrue(ranking.contains("#1"));
        assertTrue(ranking.contains("#2"));
        assertTrue(ranking.contains("#3"));
        assertTrue(ranking.contains("João Silva"));
        assertTrue(ranking.contains("Maria Souza"));
        assertTrue(ranking.contains("Pedro Alves"));
    }

    @Test
    void testVisualizarRankingDesafioApenasParticipantesPodemVer() {
        String idNaoParticipante = usuarioController.registrarUsuario("Carlos Alberto", "carlos.a@email.com", "senha101", "Bio do Carlos");
        String resultado = desafioController.visualizarRankingDesafio(idNaoParticipante, "senha101", idDesafio, 3);
        assertEquals("Apenas participantes do desafio podem ver o ranking.", resultado);
    }
    
    @Test
    void testGerarRelatorioAtividadesComAtividades() {
        LocalDate dataInicio = LocalDate.now().minusMonths(1);
        LocalDate dataFim = LocalDate.now().plusMonths(1);
        
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String hoje = LocalDate.now().format(formatter);
        
        desafioController.ingressarNoDesafio(idUsuarioCriador, senhaCriador, idDesafio);

        String idCheckin1 = desafioController.registrarCheckin(idUsuarioCriador, senhaCriador, idDesafio, hoje + " 10:00:00", "Corrida", 60, "ALTA", 500, 10);
        String idCheckin2 = desafioController.registrarCheckin(idUsuarioCriador, senhaCriador, idDesafio, hoje + " 12:00:00", "Ciclismo", 90, "MODERADA", 700, 20);
        
        String relatorio = desafioController.gerarRelatorioAtividades(idUsuarioCriador, senhaCriador, dataInicio, dataFim);
        
        assertNotNull(relatorio);
        assertTrue(relatorio.contains("Atividades de João Silva"));
        assertTrue(relatorio.contains(hoje));
        
        String mensagemEsperada = "Atividades de João Silva (" + dataInicio.format(formatter) + " a " + dataFim.format(formatter) + ") | ";
        
        mensagemEsperada += hoje + " Maratona de Leitura #" + idCheckin1 + " Corrida 60min ALTA | ";
        mensagemEsperada += hoje + " Maratona de Leitura #" + idCheckin2 + " Ciclismo 90min MODERADA";
        
        assertEquals(mensagemEsperada, relatorio);
    }
    
    @Test
    void testGerarRelatorioAtividadesSemAtividadesNoPeriodo() {
        LocalDate dataInicio = LocalDate.of(2025, 2, 1);
        LocalDate dataFim = LocalDate.of(2025, 2, 28);
        
        String relatorio = desafioController.gerarRelatorioAtividades(idUsuarioCriador, senhaCriador, dataInicio, dataFim);
        
        String mensagemEsperada = "Atividades de João Silva (01-02-2025 a 28-02-2025)";
        assertEquals(mensagemEsperada, relatorio);
    }
    
    @Test
    void testGerarRelatorioAtividadesComIntervaloInvalido() {
        LocalDate dataInicio = LocalDate.of(2025, 2, 1);
        LocalDate dataFim = LocalDate.of(2025, 1, 1);
        
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.gerarRelatorioAtividades(idUsuarioCriador, senhaCriador, dataInicio, dataFim);
        });
        
        assertEquals("erro", excecao.getMessage());
    }
    
    @Test
    void testGerarRelatorioAtividadesComIntervaloMuitoLongo() {
        LocalDate dataInicio = LocalDate.of(2025, 1, 1);
        LocalDate dataFim = LocalDate.of(2025, 5, 1);
        
        Exception excecao = assertThrows(IllegalArgumentException.class, () -> {
            desafioController.gerarRelatorioAtividades(idUsuarioCriador, senhaCriador, dataInicio, dataFim);
        });
        
        assertEquals("erro", excecao.getMessage());
    }
}