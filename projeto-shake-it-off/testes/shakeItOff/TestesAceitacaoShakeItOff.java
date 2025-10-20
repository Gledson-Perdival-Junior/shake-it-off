package shakeItOff;

import easyaccept.EasyAccept;

public class TestesAceitacaoShakeItOff {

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
