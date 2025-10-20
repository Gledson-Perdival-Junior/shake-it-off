package shakeItOff;

import java.util.HashMap;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DesafioController {
	private HashMap<String,Desafio> desafios;
	private int nextDesafioId;
	private int nextCheckinId;
	private UsuarioController usuarioController;
	
	
	public DesafioController(UsuarioController usuarioController) {
		this.desafios = new HashMap<>();
		this.nextDesafioId =1;
		this.nextCheckinId = 1;
		this.usuarioController = usuarioController;
	}

	public String criarDesafio(String idUsuario, String senha, String titulo, String descricao, LocalDate inicio, LocalDate fim, int metaDiariaMin, String estrategiaPontuacao) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		if(metaDiariaMin <= 0) {
			throw new IllegalArgumentException("Meta diaria nao pode ser menor do que zero");
		}
		
		if(fim.isBefore(inicio)) {
			throw new IllegalArgumentException("O tempo final tem que ser maior do que o inicio");
		}
		
		String idDesafio = "";
		Desafio des1 = new Desafio(idUsuario, senha, titulo, descricao, inicio, fim, metaDiariaMin, estrategiaPontuacao);
		des1.setNomeUsuario(usuarioController.getUsuario(idUsuario).getNome());
		idDesafio = "DSF" + nextDesafioId;
		nextDesafioId++;
		desafios.put(idDesafio, des1);
		des1.setIdDesafio(idDesafio);
		return idDesafio;	
	}
	
	public String ingressarNoDesafio(String idUsuario, String senha, String idDesafio) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		if(!desafios.containsKey(idDesafio)) {
			throw new IllegalArgumentException("O desafio não existe");
		}
		
		if(!usuarioController.getUsuarios().containsKey(idUsuario)) {
			throw new IllegalArgumentException("O usuario não existe");
		}
		
		if(desafios.get(idDesafio).getIntegrantes().containsKey(idUsuario)) {
			throw new IllegalArgumentException("O usuario ja esta cadastrado no desafio");
		}
		
		if(LocalDate.now().isBefore(desafios.get(idDesafio).getInicio()) || LocalDate.now().isAfter(desafios.get(idDesafio).getFim())) {
			throw new IllegalArgumentException("Não foi possivel entrar no desafio");
		}
		
		desafios.get(idDesafio).getIntegrantes().put(idUsuario, usuarioController.getUsuario(idUsuario));
		return "Você está participando!";
	}
	
	public String listarDesafios(String idUsuario, String senha) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		String out = "";
		for(Desafio des : desafios.values()) {
			out += des.toString() + "\n" + des.getIntegrantes().size() + "\n";
		}
		return out;
	}
	
	public String listarDesafiosAtivos(String idUsuario, String senha) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		LocalDate agora = LocalDate.now();
		String out = "";
		for(Desafio des : desafios.values()) {
			if(des.getInicio().isBefore(agora) && des.getFim().isAfter(agora)) {
				out += des.toString() + "\n" + des.getIntegrantes().size() + "\n";
			}
		}
		return out;
	}
	
	public String registrarCheckin(String idUsuario, String senha, String idDesafio, String dataHoraStr, String atividade, int duracaoMin, String intensidade, int calorias, int distancia) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		Desafio desafio = desafios.get(idDesafio);
		if(desafio == null) {
			throw new IllegalArgumentException("O desafio nao existe.");
		}

		//verifica se o dataHora esta no periodo de tempo do desafio
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        LocalDateTime localDate = LocalDateTime.parse(dataHoraStr, formatter);
		
        LocalDate data = localDate.toLocalDate();
		if(!(desafio.getInicio().isBefore(data) && desafio.getFim().isAfter(data))) {
			throw new IllegalArgumentException("Data Inválida");
		}
		//verifica se o desafio eh do dia de hoje
		if(!data.isEqual(LocalDate.now())) {
			throw new IllegalArgumentException("Data Inválida");
		}
		
		//verifica se o usuario esta inscrito no desafio
		if(desafio.getIntegrante(idUsuario) == null) {
			throw new IllegalArgumentException("Usuario nao integrante");
		}
		
		String nomeUsuario = usuarioController.getUsuario(idUsuario).getNome();
		
		String checkinId = "CHK" + nextCheckinId;
		
		CheckIn checkin = new CheckIn(checkinId, idUsuario, nomeUsuario, localDate, atividade, duracaoMin, intensidade, calorias, distancia);
		
		desafio.addCheckin(idUsuario, checkin);
		
		nextCheckinId++;
		
		return checkinId;
	}
		
	
	
	public String listarCheckinsDoDesafio(String idUsuario, String senha, String idDesafio){
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);		
		
		Desafio desafio = desafios.get(idDesafio);
		
		if(desafio == null) {
			throw new IllegalArgumentException("Desafio inexistente");
		}
		
		List<CheckIn> checkins = desafio.getCheckins();
		
		if(checkins == null || checkins.size() == 0) {
			return "Ainda não houve registro de check-in.";
		}
		
		//ordenacao data/hora, mais recentes por ultimo
        Collections.sort(checkins);
        String out = "";
        for(CheckIn c : checkins) {
        	out += c.toString() + "\n";
        }
        return out;
	}
		
	
	
	public String listarCheckinsDoUsuario(String idUsuario, String senha, String idUsuarioList) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);			
		
		if(usuarioController.getUsuario(idUsuarioList) == null) {
			return "Usuário inexistente.";
		}
		
		List<Desafio> desafiosList = new ArrayList<>(desafios.values());
		HashMap<String, String> checkinsMap = new HashMap<>();
		List<CheckIn> checkinsUsuario = new ArrayList<>();
		int contadorDesafios = 0;
		for(Desafio d : desafiosList) {
			if(d.getIntegrante(idUsuarioList) != null) {
				contadorDesafios+=1;
			};
			List<CheckIn> lista = d.getCheckins(idUsuarioList);
			if(lista != null) {
				for(CheckIn c : lista) {
					checkinsUsuario.add(c);
					checkinsMap.put(c.getId(), d.getTitulo());
				}
			}
		}	
		if(contadorDesafios == 0) {
			return "Usuário não participa de nenhum desafio.";
		}
		
		if(checkinsUsuario.isEmpty()) {
			return "Ainda não houve registro de check-in.";
		}
		
		Collections.sort(checkinsUsuario);
        String out = "";
        for(CheckIn c : checkinsUsuario) {
        	out += c.toString() + "\nDesafio: " + checkinsMap.get(c.getId()) + "\n";
        }
        return out;
	}
	
	public String finalizarDesafio(String idUsuario, String senha, String idDesafio) {	
		if (idDesafio == null || "".equals(idDesafio.trim())) {
			throw new IllegalArgumentException("O id do desafio nao pode ser vazio.");
		}
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
	
		if (LocalDate.now().isAfter(this.desafios.get(idDesafio).getFim())) {
			this.desafios.get(idDesafio).setEstado("[FINALIZADO]");
			this.calcularRankingDesafio(idUsuario, senha, idDesafio);
		}
		if (!this.desafios.get(idDesafio).getIdUsuario().equals(idUsuario)) {
			return "Apenas o criador pode finalizar o desafio.";
		}
		
		LocalDate hoje = LocalDate.now();
		if (hoje.isAfter(this.desafios.get(idDesafio).getInicio()) && hoje.isBefore(this.desafios.get(idDesafio).getFim())) {
			this.desafios.get(idDesafio).setEstado("[FINALIZADO]");
			this.calcularRankingDesafio(idUsuario, senha, idDesafio);
			return "Desafio finalizado.";
		}
		
		return "Não é possível finalizar o desafio nesse momento.";
		
	}
	
	private void calculaPontuacaoUsuario(String idUsuario, String idDesafio) {
		Desafio dsf  = this.desafios.get(idDesafio);
		Usuario usr = this.usuarioController.getUsuario(idUsuario);
	
		if (dsf.getEstrategiaPontuacao().toUpperCase().equals("TEMPO")) { 
			for (CheckIn ch :dsf.getCheckins()) {
				if (ch.getIdUsuario().equals(idUsuario)) {
					if (ch.getIntensidade().toUpperCase().equals("ALTA")) {
						usr.setPontuacao(usr.getPontuacao() + ch.getDuracaoMin() * 1.2);
					} else if (ch.getIntensidade().toUpperCase().equals("MODERADA")) {
						usr.setPontuacao(usr.getPontuacao() + ch.getDuracaoMin() * 1.1);
					} else {
						usr.setPontuacao(usr.getPontuacao() + ch.getDuracaoMin());
					}
				}
			}
		} else if (this.desafios.get(idDesafio).getEstrategiaPontuacao().toUpperCase().equals("FREQUENCIA")) {
			for (CheckIn ch :dsf.getCheckins()) {
				if (ch.getIdUsuario().equals(idUsuario)) {
				usr.setPontuacao(usr.getPontuacao() + 1);
				}
			}
		} else { 
			for (CheckIn ch :dsf.getCheckins()) {
				if (ch.getIdUsuario().equals(idUsuario)) {
					usr.setPontuacao(usr.getPontuacao() + ch.getDistancia());
				}
			}
		}
	}
	
	public String calcularRankingDesafio(String idUsuario, String senha, String idDesafio) {
		if (idDesafio == null || "".equals(idDesafio.trim())) {
			throw new IllegalArgumentException("O id do desafio nao pode ser vazio.");
		}
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		Desafio dsf  = this.desafios.get(idDesafio);
		if (LocalDate.now().isAfter(dsf.getFim())) {
			dsf.setEstado("[FINALIZADO]");
		}
		if (!dsf.getIntegrantes().containsKey(idUsuario)) {
			return "Deve participar do desafio para calcular ranking.";
		}
		
		
		for (Usuario usuario : dsf.getIntegrantes().values()) {
		    usuario.setPontuacao(0);
		}
		
		for (Usuario usuario: this.desafios.get(idDesafio).getIntegrantes().values()) { 
			this.calculaPontuacaoUsuario(usuario.getId(), idDesafio);
		}
		
		dsf.getRanking().clear();
		dsf.getPontuacaoRankeada().clear();

		for (Usuario u:dsf.getIntegrantes().values()) {
			dsf.getRanking().add(u);
		}
		Collections.sort(dsf.getRanking(), new Usuario.ComparadorPorPontuacao());
		
		for (Usuario usu: dsf.getRanking()) {
			dsf.getPontuacaoRankeada().add(usu.getPontuacao());
			usu.setPontuacao(0);
		}
		
		if (dsf.getEstado().equals("[FINALIZADO]")) {
			return "Desafio ja foi finalizado.";
		}
		return "Ranking calculado.";
	}

	public String visualizarRankingDesafio(String idUsuario, String senha, String idDesafio, int topN) {

		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		Desafio dsf  = this.desafios.get(idDesafio);
		String out = dsf.getTitulo() + " | ";
		if(!dsf.getIntegrantes().containsKey(idUsuario)) {
			return "Apenas participantes do desafio podem ver o ranking.";
		}
		
		if (dsf.getEstado().equals("[FINALIZADO]")) {
			if (topN <= dsf.getRanking().size()) {
				for(int i = 0; i < topN; i++) {
					Usuario usr = dsf.getRanking().get(i);
					out += "#" + (i + 1) + " " + usr.getId() + " " + usr.getNome() + " - " + dsf.getPontuacaoRankeada().get(i) + " pts | ";
				}
			}
			out = out.substring(0, out.length() - 3);
			
			return out;
		}

		calcularRankingDesafio(idUsuario, senha, idDesafio);
		if (topN <= dsf.getRanking().size()) {
			for(int i = 0; i < topN; i++) {
				Usuario usr = dsf.getRanking().get(i);
				out += "#" + (i + 1) + " " + usr.getId() + " " + usr.getNome() + " - " + dsf.getPontuacaoRankeada().get(i) + " pts | ";
			}
		}
		out = out.substring(0, out.length() - 3);
		
		return out;
	}
	
	public String gerarRelatorioAtividades(String idUsuario, String senha, LocalDate inicio, LocalDate fim) {
	    usuarioController.verificaAutenticacao(idUsuario, senha);
	   
	    if (fim.isBefore(inicio)) {
	        throw new IllegalArgumentException("erro");
	    }
	    if (ChronoUnit.DAYS.between(inicio, fim) > 90) {
	        throw new IllegalArgumentException("erro");
	    }
	    
	    String out = "Atividades de " + usuarioController.getUsuario(idUsuario).getNome() + " (" + inicio.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + " a " + fim.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + ") | ";
	    List<String> atividadesNoPeriodo = new ArrayList<>();
	    
	    for (Desafio dsf : desafios.values()) {
	        if (dsf.getIntegrantes().containsKey(idUsuario)) {
	            List<CheckIn> checkInsUsuario = dsf.getCheckins(idUsuario);
	            if (checkInsUsuario != null) {
	                for (CheckIn chk : checkInsUsuario) {
	                LocalDate dataCheckIn = chk.getData().toLocalDate();
	                if (!dataCheckIn.isBefore(inicio) && !dataCheckIn.isAfter(fim)) {
	                    String atividade = dataCheckIn.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) +  " " + dsf.getTitulo() + " #" + chk.getId() + " " + chk.getAtividade() + " " + chk.getDuracaoMin() + "min " + chk.getIntensidade();
	                    atividadesNoPeriodo.add(atividade);
	                	}
	                }
	            }
	        }
	    }
	
	    if (atividadesNoPeriodo.isEmpty()) {
	        return "Atividades de " + usuarioController.getUsuario(idUsuario).getNome() + " (" + inicio.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + " a " + fim.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) + ")";
	    }
	
	    atividadesNoPeriodo.sort(String::compareTo);

	    for (String atividade : atividadesNoPeriodo) {
	        out += atividade + " | ";
	    }
	    
	    out = out.substring(0, out.length() - 3);
	    return out;
	}

	public String curtirCheckin(String idUsuario, String senha, String idDesafio, String idCheckin) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		if(!desafios.containsKey(idDesafio)) {
			throw new IllegalArgumentException("O desafio não existe");
		}
		
		Desafio desafio = desafios.get(idDesafio);
		
		if(desafio.getCheckin(idCheckin) == null) {
			throw new IllegalArgumentException("O checkin não existe");
		}
		
		if(desafio.getIntegrante(idUsuario) == null) {
			return "Deve participar do desafio para curtir check in dele.";
		}
		
		desafio.getCheckin(idCheckin).adicionaLike(idUsuario);
		
		return null;
	}
	
	public String comentarCheckin(String idUsuario,String senha,String idDesafio,String idCheckin, String comentario) {
		//metodo verifica senha e usuario
		usuarioController.verificaAutenticacao(idUsuario, senha);
		
		if(!desafios.containsKey(idDesafio)) {
			throw new IllegalArgumentException("O desafio não existe");
		}
		
		Usuario usuario = usuarioController.getUsuario(idUsuario);
		
		Desafio desafio = desafios.get(idDesafio);
		
		if(desafio.getCheckin(idCheckin) == null) {
			throw new IllegalArgumentException("O checkin não existe");
		}
		
		if(desafio.getIntegrante(idUsuario) == null) {
			return "Deve participar do desafio para comentar check in dele.";
		}
		
		if(comentario.isEmpty()) {
			return "Comentário não pode ser vazio.";
		}
		
		desafio.getCheckin(idCheckin).adicionaComentario(usuario, comentario);
		
		return null;
	}
}