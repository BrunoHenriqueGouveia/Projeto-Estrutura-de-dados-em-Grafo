package Mapa;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 *
 * @author bruno.hgsilva3
 */
public class Mapa extends javax.swing.JFrame {

    private int num = 0, origem = -1, destino = -1;
    private final static int portaria1 = 0;
    private final static int portaria2 = 1;
    private final static int biblioteca = 2;
    private final static int pracaP1 = 3;
    private final static int p1AlimentacaoEntradaDaFrente = 4;
    private final static int p1AlimentacaoEntradaLateral = 5;
    private final static int gastronomia = 6;
    private final static int academico1Entrada1 = 7;
    private final static int academico1Entrada2 = 8;
    private final static int academico1Entrada3 = 9;
    private final static int academico1Entrada4 = 10;
    private final static int academico1Entrada5 = 11;
    private final static int academico1Entrada6 = 12;
    private final static int academico1Entrada7 = 13;
    private final static int p2Alimentacao = 14;
    private final static int academia = 15;
    private final static int corredo = 16;
    private final static int diretoria = 17;
    private final static int pracaEntreAcademico1e2 = 18;
    private final static int academico2Entrada1 = 19;
    private final static int academico2Entrada2 = 20;
    private final static int academico2Entrada3 = 21;
    private final static int academico2Entrada4 = 22;
    private final static int academico2Entrada5 = 23;
    private final static int academico2Entrada6 = 24;
    private final static int auditorio = 25;
    private final static int LabDesign = 26;
    private final static int p3AlimentacaoEntradaLateralLaboratorio = 27;
    private final static int p3AlimentacaoEntradaLateralQuadra = 28;
    private final static int teletubies = 29;
    private final static int ginasio = 30;
    private final static int quadraFutsal = 31;
    private final static int quadraSociety1 = 32;
    private final static int quadraSociety2 = 33;
    private final static int quadraTenis1 = 34;
    private final static int quadraTenis2 = 35;
    private final static int portaria3 = 36;
    private final static int armazen = 37;
    private final static int reitoria = 38;

    private final static String nomeLocalizacao[] = {"portaria1", "portaria2", "biblioteca", "praca P1", "p1 Alimentacao Entrada Da Frente", "p1 Alimentacao Entrada Lateral",
        "gastronomia", "academico1 Entrada1", "academico1 Entrada2", "academico1 Entrada3", "academico1 Entrada4", "academico1 Entrada5",
        "academico1 Entrada6", "academico1 Entrada7", "p2 Alimentacao", "academia", "corredo", "Coordenação", "praca Entre Academico 1 e 2",
        "academico2 Entrada1", "academico2 Entrada2", "academico2 Entrada3", "academico2 Entrada4", "academico2 Entrada5", "academico2 Entrada6",
        "auditorio", "LabDesign", "p3 Alimentacao Entrada Lateral Laboratorio", "p3 Alimentacao Entrada Lateral Quadra", "teletubies", "ginasio",
        "quadra Futsal", "quadra Society1", "quadra Society2", "quadra Tenis1 ", "quadra Tenis2", "portaria3", "armazen ", "reitoria"};

    /**
     * Creates new form Mapa
     */
    // Método para selecionar a localização atual e o destino
private void selecionarLocalizacao(int local, String nomeLocal) {
    // Verifica se o estado atual é 0 (esperando a seleção da localização atual)
    if (num == 0) {
        // Exibe uma caixa de diálogo para confirmar a localização atual
        if (JOptionPane.showConfirmDialog(null, "Confirma que sua localização atual é: " + nomeLocal) == 0) {
            // Se o usuário confirmar, atualiza os rótulos da interface gráfica
            jlbSelecioneAtual.setText("Sua Localização Atual é:");
            jblLocalizaoAtual.setText(nomeLocal);
            jblLocalizaoAtual.setVisible(true); // Torna visível o rótulo da localização atual
            jlbSelecioneDestino.setVisible(true); // Torna visível o rótulo para selecionar o destino
            num = 1; // Muda para o estado de seleção de destino
            origem = local; // Define a origem como a localização selecionada
        } else {
            // Se o usuário não confirmar, exibe uma mensagem de erro
            JOptionPane.showMessageDialog(null, "Selecione sua localização atual!!");
        }
    // Verifica se o estado atual é 1 (esperando a seleção do destino)
    } else if (num == 1) {
        // Exibe uma caixa de diálogo para confirmar a localização de destino
        if (JOptionPane.showConfirmDialog(null, "Confirma que sua localização destino é: " + nomeLocal) == 0) {
            // Se o usuário confirmar, atualiza os rótulos da interface gráfica
            jlbSelecioneDestino.setText("Sua Localização destino é:");
            jblLocalizaoDestino.setText(nomeLocal);
            jblLocalizaoDestino.setVisible(true); // Torna visível o rótulo da localização de destino
            num = 2; // Muda para o estado de cálculo do caminho
            destino = local; // Define o destino como a localização selecionada

            // Chama o método para calcular o caminho
            if (num == 2) {
                calcularCaminho(); // Chama o método que calcula o caminho
            } else {
                // Esta parte nunca será alcançada, pois num já foi definido como 2
                JOptionPane.showMessageDialog(null, "erro no destino");
            }
        } else {
            // Se o usuário não confirmar, exibe uma mensagem de erro
            JOptionPane.showMessageDialog(null, "Informe sua localização atual!!");
        }
    }
}

    private void calcularCaminho() {
        try {
            // Aqui você chama o algoritmo de Dijkstra
            Grafo mapa = new Grafo(39);

            // (Aresta)
            mapa.criarAresta(portaria1, academico1Entrada2, 62);
            mapa.criarAresta(portaria1, biblioteca, 67);
            mapa.criarAresta(portaria1, academico1Entrada1, 85);
            mapa.criarAresta(biblioteca, reitoria, 46);
            mapa.criarAresta(biblioteca, pracaP1, 33);
            //mapa.criarAresta(biblioteca, p1AlimentacaoEntradaDaFrente, 2);
            mapa.criarAresta(biblioteca, academico1Entrada1, 67);
            mapa.criarAresta(reitoria, p1AlimentacaoEntradaDaFrente, 27);
            mapa.criarAresta(reitoria, pracaP1, 33);
            mapa.criarAresta(p1AlimentacaoEntradaDaFrente, p1AlimentacaoEntradaDaFrente, 20);
            mapa.criarAresta(pracaP1, p1AlimentacaoEntradaLateral, 51);
            mapa.criarAresta(academico1Entrada1, p1AlimentacaoEntradaLateral, 42);
            mapa.criarAresta(academico1Entrada1, pracaP1, 40);
            mapa.criarAresta(academico1Entrada1, academico1Entrada2, 43);
            mapa.criarAresta(p1AlimentacaoEntradaLateral, gastronomia, 50);
            mapa.criarAresta(p1AlimentacaoEntradaLateral, corredo, 38);
            mapa.criarAresta(gastronomia, corredo, 28);
            mapa.criarAresta(corredo, pracaEntreAcademico1e2, 104);
            mapa.criarAresta(corredo, diretoria, 45);
            mapa.criarAresta(pracaEntreAcademico1e2, p2Alimentacao, 75);
            // mapa.criarAresta(pracaEntreAcademico1e2, academico2Entrada6, 2);
            // mapa.criarAresta(pracaEntreAcademico1e2, academico1Entrada7, 2);
            mapa.criarAresta(p2Alimentacao, academia, 30);
            mapa.criarAresta(p2Alimentacao, academico1Entrada7, 20);
            mapa.criarAresta(academico1Entrada7, academico1Entrada6, 29);
            mapa.criarAresta(p2Alimentacao, academico2Entrada6, 45);
            mapa.criarAresta(academia, academico1Entrada7, 47);
            mapa.criarAresta(academia, academico2Entrada6, 34);
            mapa.criarAresta(academico1Entrada6, academico1Entrada5, 32);
            mapa.criarAresta(academico1Entrada5, auditorio, 74);
            mapa.criarAresta(academico1Entrada5, academico1Entrada4, 44);
            mapa.criarAresta(academico1Entrada5, portaria2, 75);
            mapa.criarAresta(academico1Entrada4, portaria2, 72);
            mapa.criarAresta(auditorio, portaria2, 65);
            mapa.criarAresta(academico1Entrada4, academico1Entrada3, 54);
            mapa.criarAresta(academico1Entrada3, academico1Entrada2, 49);
            mapa.criarAresta(portaria1, portaria2, 151);
            mapa.criarAresta(academico2Entrada6, ginasio, 52);
            mapa.criarAresta(academico2Entrada6, academico2Entrada5, 49);
            mapa.criarAresta(academico2Entrada5, ginasio, 43);
            mapa.criarAresta(quadraFutsal, ginasio, 18);
            mapa.criarAresta(quadraFutsal, academico2Entrada5, 33);
            mapa.criarAresta(quadraFutsal, quadraSociety1, 11);
            mapa.criarAresta(quadraSociety1, quadraSociety2, 20);
            mapa.criarAresta(quadraSociety2, quadraTenis1, 5);
            mapa.criarAresta(quadraTenis1, quadraTenis2, 10);
            mapa.criarAresta(quadraTenis2, portaria3, 60);
            mapa.criarAresta(quadraTenis2, armazen, 50);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, armazen, 120);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, academico2Entrada5, 42);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, academico2Entrada4, 41);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraSociety1, 47);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraTenis1, 71);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraFutsal, 58);
            mapa.criarAresta(academico2Entrada4, academico2Entrada5, 45);
            mapa.criarAresta(academico2Entrada2, academico2Entrada3, 37);
            // mapa.criarAresta(academico2Entrada4, academico2Entrada3, 54);
            mapa.criarAresta(academico2Entrada4, p3AlimentacaoEntradaLateralLaboratorio, 26);
            //mapa.criarAresta(academico2Entrada4, LabDesign, 2);
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, LabDesign, 39);
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, teletubies, 55);
            mapa.criarAresta(armazen, teletubies, 99);
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, teletubies, 71);
            mapa.criarAresta(quadraSociety2, teletubies, 102);
            mapa.criarAresta(quadraTenis1, teletubies, 102);
            mapa.criarAresta(quadraTenis2, teletubies, 104);
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, academico2Entrada3, 45);
            mapa.criarAresta(academico2Entrada3, LabDesign, 31);
            mapa.criarAresta(academico2Entrada2, academico2Entrada1, 38);
            mapa.criarAresta(academico2Entrada1, diretoria, 37);
            mapa.criarAresta(armazen, portaria3, 74);

            List<Integer> caminho = mapa.caminhoMin(origem, destino);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < caminho.size(); i++) {
                sb.append(nomeLocalizacao[caminho.get(i)]);

                if (i < caminho.size() - 1) {
                    sb.append(" =>\n ");
                    linhaCaminho(caminho.get(i), caminho.get(i + 1));
                }
            }
            JOptionPane.showMessageDialog(null, "Caminho: " + sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao calcular o caminho.");
        }
    }

    // deixa as linha do caminho visivel
    private void linhaCaminho(int origem, int destino) {
        // portaria 1 , portaria 2
        if ((origem == 0 || origem == 1) && (destino == 1 || destino == 0)) {
            linhaPortaria1Portaria2.setVisible(true);
            linha2Portaria1Portaria2.setVisible(true);
        }// portaria 1 , academico 1 entrada 1
        else if ((origem == 0 || origem == 7) && (destino == 7 || destino == 0)) {
            linhaEntrada1.setVisible(true);
            linha2A1E1.setVisible(true);

        } // portaria 1 , academico 1 entrada 2
        else if ((origem == 0 || origem == 8) && (destino == 8 || destino == 0)) {
            linhaEntrada1.setVisible(true);
            linhaA1E2.setVisible(true);
        } // portaria 1 , biblioteca
        else if ((origem == 0 || origem == 2) && (destino == 2 || destino == 0)) {
            linhaEntrada1.setVisible(true);
            linhaBiblioteca.setVisible(true);
        } // biblioteca , reitoria
        else if ((origem == 2 || origem == 38) && (destino == 38 || destino == 2)) {
            linhaBiblioteca_Reitoria.setVisible(true);
            System.out.println("TesteMapa.Mapa.linhaCaminho()");
        } // biblioteca 2, pracaP1 3
        else if ((origem == 2 || origem == 3) && (destino == 3 || destino == 2)) {
            linhaBiblioteca_Praca.setVisible(true);
        } // biblioteca 2,academico 1 e1 local7
        else if ((origem == 2 || origem == 7) && (destino == 7 || destino == 2)) {
            linhaBiblioteca.setVisible(true);
            linha2A1E1.setVisible(true);
        } // reitoria 38 ,praca alimentacao frente 4 
        else if ((origem == 38 || origem == 4) && (destino == 4 || destino == 38)) {
            linhaReitoria_P1.setVisible(true);
        } // reitoria 38 ,praca1 3
        else if ((origem == 38 || origem == 3) && (destino == 3 || destino == 38)) {
            linhaPraca_Reitoria.setVisible(true);
        } // praca alimentacao frente 4  , praca alimentacao lateral 5
        else if ((origem == 4 || origem == 5) && (destino == 5 || destino == 4)) {
            linhaEntradaP1LadoFrente_LadoLateral.setVisible(true);
        } // academico 1 e1 7 , praca alimentacao lateral 5
        else if ((origem == 7 || origem == 5) && (destino == 5 || destino == 7)) {
            linhaA1E1.setVisible(true);
        }// academico 1 e1 7 ,academico 1 e2 8
        else if ((origem == 7 || origem == 8) && (destino == 8 || destino == 7)) {
            linha2A1E1.setVisible(true);
            linhaA1E2.setVisible(true);
        }//p1lateral 5,gastronomia 6
        else if ((origem == 5 || origem == 6) && (destino == 5 || destino == 6)) {
            linhaCorredor_P1.setVisible(true);
            linhaGastronomia.setVisible(true);
        } //p1lateral 5,corredo 16
        else if ((origem == 5 || origem == 16) && (destino == 5 || destino == 16)) {
            linhaCorredor_P1.setVisible(true);

        } //gastronomia 6,corredo 16
        else if ((origem == 6 || origem == 16) && (destino == 6 || destino == 16)) {
            linhaGastronomia.setVisible(true);

        } //pracaEntreAcademico1e2 = 18;,corredo 16
        else if ((origem == 18 || origem == 16) && (destino == 18 || destino == 16)) {
            linhaCorredor_DT.setVisible(true);
            linhaPracaEntreA1eA2LadoCorredo.setVisible(true);

        } //diretoria = 17,corredo 16
        else if ((origem == 17 || origem == 16) && (destino == 17 || destino == 16)) {
            linhaCorredor_DT.setVisible(true);
            linhaDiretoria.setVisible(true);

        } //pracaEntreAcademico1e2 = 18; p2Alimentacao = 14
        else if ((origem == 18 || origem == 14) && (destino == 18 || destino == 14)) {

            linhaPracaEntreA1eA2_P2.setVisible(true);

        } //academia = 15; p2Alimentacao = 14
        else if ((origem == 15 || origem == 14) && (destino == 15 || destino == 14)) {
            linhaP2_academia.setVisible(true);
            linhaAcademiaLadoQuadra.setVisible(true);

        } //academico1Entrada7 = 13; p2Alimentacao = 14
        else if ((origem == 13 || origem == 14) && (destino == 13 || destino == 14)) {

            linhaA1E7_P2.setVisible(true);

        } //academico1Entrada7 = 13;academico1Entrada6 = 12;
        else if ((origem == 13 || origem == 12) && (destino == 13 || destino == 12)) {

            linhaA1E6_A1E7.setVisible(true);

        } //p2Alimentacao = 14;academico2Entrada6 = 24;
        else if ((origem == 14 || origem == 24) && (destino == 14 || destino == 24)) {

            linhaP2_academia.setVisible(true);
            linhaAcademia_A2E6.setVisible(true);

        } //academia = 15;academico2Entrada6 = 24;
        else if ((origem == 15 || origem == 24) && (destino == 15 || destino == 24)) {

            linhaAcademiaLadoQuadra.setVisible(true);
            linhaAcademia_A2E6.setVisible(true);

        }//academia = 15;academico1Entrada7 = 13;
        else if ((origem == 15 || origem == 13) && (destino == 15 || destino == 13)) {
            linhaA1E7_Academia.setVisible(true);

        } //academico2Entrada5 = 23;academico2Entrada6 = 24;
        else if ((origem == 23 || origem == 24) && (destino == 23 || destino == 24)) {

            linhaA2E6_A2E5.setVisible(true);

        } //academico1Entrada6 = 12;academico1Entrada5 = 11;
        else if ((origem == 11 || origem == 12) && (destino == 11 || destino == 12)) {

            linhaA1E5_A1E6.setVisible(true);

        } // auditorio = 25;academico1Entrada5 = 11;
        else if ((origem == 11 || origem == 25) && (destino == 11 || destino == 25)) {

            linhaA1E5.setVisible(true);
            linhaAuditorio.setVisible(true);

        } // academico1Entrada4 = 10;academico1Entrada5 = 11;
        else if ((origem == 11 || origem == 10) && (destino == 11 || destino == 10)) {

            linhaA1E5.setVisible(true);
            linhaA1E4.setVisible(true);

        } // portaria2 = 1;academico1Entrada5 = 11;
        else if ((origem == 11 || origem == 1) && (destino == 11 || destino == 1)) {

            linhaA1E5.setVisible(true);
            linhaEntrada2.setVisible(true);

        } // portaria2 = 1;academico1Entrada4 = 10;
        else if ((origem == 10 || origem == 1) && (destino == 10 || destino == 1)) {

            linhaA1E4.setVisible(true);
            linhaEntrada2.setVisible(true);

        } // portaria2 = 1; auditorio = 25;
        else if ((origem == 25 || origem == 1) && (destino == 25 || destino == 1)) {

            linhaAuditorio.setVisible(true);
            linhaEntrada2.setVisible(true);

        } // academico1Entrada3 = 9;academico1Entrada4 = 10;
        else if ((origem == 10 || origem == 9) && (destino == 10 || destino == 9)) {

            linhaA1E3_A1E4.setVisible(true);

        } // academico1Entrada3 = 9;academico1Entrada2 = 8;
        else if ((origem == 8 || origem == 9) && (destino == 8 || destino == 9)) {

            linhaA1E2_A1E3.setVisible(true);

        } // academico2Entrada6 = 24;ginasio = 30;
        else if ((origem == 24 || origem == 30) && (destino == 24 || destino == 30)) {
            linhaGinasio.setVisible(true);
            linhaA2E6_A2E5.setVisible(true);

        } // quadraFutsal = 31;ginasio = 30;
        else if ((origem == 31 || origem == 30) && (destino == 31 || destino == 30)) {
            linhaGinasio_QuadraFutsal.setVisible(true);
        } // quadraFutsal = 31;academico2Entrada5 = 23;
        else if ((origem == 31 || origem == 23) && (destino == 31 || destino == 23)) {
            linhaQuadraFutsal_A2E5.setVisible(true);
        } // quadraFutsal = 31;quadraSociety1 = 32;
        else if ((origem == 31 || origem == 32) && (destino == 31 || destino == 32)) {
            linhaQuadraFutsal_Futebol.setVisible(true);
        } // quadraSociety1 = 33;;quadraSociety1 = 32;
        else if ((origem == 33 || origem == 32) && (destino == 33 || destino == 32)) {
            linhaQ1_Q2.setVisible(true);
        } // p3AlimentacaoEntradaLateralQuadra = 28;academico2Entrada5 = 23;
        else if ((origem == 28 || origem == 23) && (destino == 28 || destino == 23)) {
            linhaA2E5_P3.setVisible(true);
            linhaP3.setVisible(true);
        } // p3AlimentacaoEntradaLateralQuadra = 28;academico2Entrada4 = 22;
        else if ((origem == 28 || origem == 22) && (destino == 28 || destino == 22)) {
            linhaA2E4.setVisible(true);
            linhaP3.setVisible(true);
        } // p3AlimentacaoEntradaLateralQuadra = 28;quadraSociety1 = 32;
        else if ((origem == 28 || origem == 32) && (destino == 28 || destino == 32)) {
            linhaQuadraFutebol.setVisible(true);
            linhaP3.setVisible(true);
        } // p3AlimentacaoEntradaLateralQuadra = 28;quadratenis = 34;
        else if ((origem == 28 || origem == 34) && (destino == 28 || destino == 34)) {
            linhaQuadraTenis.setVisible(true);
            linhaP3LadoQuadra.setVisible(true);
        } // p3AlimentacaoEntradaLateralQuadra = 28;quadraFutsal = 31;
        else if ((origem == 28 || origem == 31) && (destino == 28 || destino == 31)) {
            linhaP3.setVisible(true);
            linhaQuadraFutebol.setVisible(true);
        } //academico2Entrada2 = 20;academico2Entrada3 = 21;
        else if ((origem == 20 || origem == 21) && (destino == 20 || destino == 21)) {
            linhaA2E2_A2E3.setVisible(true);
        } //academico2Entrada4 = 22;p3AlimentacaoEntradaLateralLaboratorio = 27;
        else if ((origem == 22 || origem == 27) && (destino == 22 || destino == 27)) {
            linhaA2E4_P3.setVisible(true);
        } //LabDesign = 26;p3AlimentacaoEntradaLateralLaboratorio = 27;
        else if ((origem == 26 || origem == 27) && (destino == 26 || destino == 27)) {
            linhaP3LadoLab.setVisible(true);
        } //teletubies = 29;p3AlimentacaoEntradaLateralLaboratorio = 27;
        else if ((origem == 29 || origem == 27) && (destino == 29 || destino == 27)) {
            linhaP3_Teletubies.setVisible(true);
        } //teletubies = 29;p3AlimentacaoEntradaLateralLaboratorio = 28;
        else if ((origem == 29 || origem == 28) && (destino == 29 || destino == 28)) {
            linhaTeletubies.setVisible(true);
            linhaP3LadoQuadra.setVisible(true);
        } //teletubies = 29;quadraSociety2 = 33;
        else if ((origem == 29 || origem == 33) && (destino == 29 || destino == 33)) {
            linhaTeletubies.setVisible(true);
            linhaQuadraTenis.setVisible(true);
        } //teletubies = 29;quadraTenis1 = 34;
        else if ((origem == 29 || origem == 34) && (destino == 29 || destino == 34)) {
            linhaTeletubies.setVisible(true);
            linhaQuadraTenis.setVisible(true);
        } //academico2Entrada3 = 21;p3AlimentacaoEntradaLateralLaboratorio = 27;
        else if ((origem == 21 || origem == 27) && (destino == 21 || destino == 27)) {
            linhaP3LadoLab.setVisible(true);
        } //academico2Entrada3 = 21;LabDesign = 26;
        else if ((origem == 21 || origem == 26) && (destino == 21 || destino == 26)) {
            linhaA2E3_lab.setVisible(true);
        } //academico2Entrada2 = 20;academico2Entrada1= 19;
        else if ((origem == 20 || origem == 19) && (destino == 20 || destino == 19)) {
            linhaA2E1_E2.setVisible(true);
            linhaA2E2_E1.setVisible(true);
        } //diretoria = 17;academico2Entrada1= 19;
        else if ((origem == 17 || origem == 19) && (destino == 17 || destino == 19)) {
            linhaDiretoria_A2E1.setVisible(true);
        }
        
        //praca p1 3; p1Lateral 5
        else if ((origem == 3 || origem == 5) && (destino == 3|| destino == 5)) {
            linhaPraca_A1E1.setVisible(true);
            linhaPraca_P1lateral.setVisible(true);
        }
        
        //praca p1 3; academico 1 E1 = 7
        else if ((origem == 3 || origem == 7) && (destino == 3|| destino == 7)) {
            linhaPraca_A1E1.setVisible(true);
         
        }
        //ginasio = 30; academico 2 E5 = 23;
        else if ((origem == 30 || origem == 23) && (destino == 30|| destino == 23)) {
            linhaGinasio.setVisible(true);
         
        }
        
        //academico2Entrada4 = 22; academico2Entrada5 = 23;
        else if ((origem == 22 || origem == 23) && (destino == 22|| destino == 23)) {
            linhaA2E5_P3.setVisible(true);
            linhaA2E4.setVisible(true);
         
        }

    }

    public Mapa() throws Exception {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jbPortaria2 = new javax.swing.JButton();
        jbPortaria1 = new javax.swing.JButton();
        jbAcademico1Entrada2 = new javax.swing.JButton();
        jbAcademico1Entrada1 = new javax.swing.JButton();
        jbAuditorio = new javax.swing.JButton();
        jbAcademico2Entrada6 = new javax.swing.JButton();
        jbCorredo = new javax.swing.JButton();
        jbGinasio = new javax.swing.JButton();
        jbDiretoria = new javax.swing.JButton();
        jbPraca1 = new javax.swing.JButton();
        jbReitoria = new javax.swing.JButton();
        jbP1AlimentacaoEntradaDaFrente = new javax.swing.JButton();
        jbP1AlimentacaoEntradaLateral = new javax.swing.JButton();
        jbGastronomia = new javax.swing.JButton();
        jbBiblioteca = new javax.swing.JButton();
        jbP2Alimentacao = new javax.swing.JButton();
        jbAcademico1Entrada4 = new javax.swing.JButton();
        jbAcademia = new javax.swing.JButton();
        jbAcademico1Entrada5 = new javax.swing.JButton();
        jbAcademico1Entrada6 = new javax.swing.JButton();
        jbAcademico1Entrada7 = new javax.swing.JButton();
        jbAcademico2Entrada2 = new javax.swing.JButton();
        jbAcademico2Entrada3 = new javax.swing.JButton();
        jbP3AlimentacaoEntradaLateralQuadra = new javax.swing.JButton();
        jbAcademico1Entrada3 = new javax.swing.JButton();
        jbAcademico2Entrada5 = new javax.swing.JButton();
        jbPracaEntreAcademico1e2 = new javax.swing.JButton();
        jbP3AlimentacaoEntradaLateralLaboratorio = new javax.swing.JButton();
        jbAcademico2Entrada1 = new javax.swing.JButton();
        jbTeletubies = new javax.swing.JButton();
        jbQuadraSociety1 = new javax.swing.JButton();
        jbQuadraSociety2 = new javax.swing.JButton();
        jbAcademico2Entrada4 = new javax.swing.JButton();
        jbLabDesign1 = new javax.swing.JButton();
        jbQuadraFutsal = new javax.swing.JButton();
        jbQuadraTenis1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jlbSelecioneDestino = new javax.swing.JLabel();
        jlbSelecioneAtual = new javax.swing.JLabel();
        jblLocalizaoDestino = new javax.swing.JLabel();
        jblLocalizaoAtual = new javax.swing.JLabel();
        linhaDiretoria_A2E1 = new javax.swing.JLabel();
        linhaPortaria1Portaria2 = new javax.swing.JLabel();
        linha2Portaria1Portaria2 = new javax.swing.JLabel();
        linhaEntrada2 = new javax.swing.JLabel();
        linhaAuditorio = new javax.swing.JLabel();
        linhaA1E5_A1E6 = new javax.swing.JLabel();
        linhaA1E6_A1E7 = new javax.swing.JLabel();
        linhaA1E7_P2 = new javax.swing.JLabel();
        linhaA1E7_Academia = new javax.swing.JLabel();
        linhaAcademia_A2E6 = new javax.swing.JLabel();
        linhaA2E6_A2E5 = new javax.swing.JLabel();
        linhaA1E1 = new javax.swing.JLabel();
        linha2A1E1 = new javax.swing.JLabel();
        linhaDiretoria = new javax.swing.JLabel();
        linhaBiblioteca = new javax.swing.JLabel();
        linhaBiblioteca_Reitoria = new javax.swing.JLabel();
        linhaCorredor_P1 = new javax.swing.JLabel();
        linhaCorredor_DT = new javax.swing.JLabel();
        linhaPracaEntreA1eA2LadoCorredo = new javax.swing.JLabel();
        linhaPracaEntreA1eA2_P2 = new javax.swing.JLabel();
        linhaGastronomia = new javax.swing.JLabel();
        linhaA2E4 = new javax.swing.JLabel();
        linhaP3_Teletubies = new javax.swing.JLabel();
        linhaTeletubies = new javax.swing.JLabel();
        linhaP3LadoQuadra = new javax.swing.JLabel();
        linhaEntrada1 = new javax.swing.JLabel();
        linhaReitoria_P1 = new javax.swing.JLabel();
        linhaPraca_Reitoria = new javax.swing.JLabel();
        linhaPraca_A1E1 = new javax.swing.JLabel();
        linhaA1E2 = new javax.swing.JLabel();
        linhaA1E2_A1E3 = new javax.swing.JLabel();
        linhaA1E3_A1E4 = new javax.swing.JLabel();
        linhaA1E4 = new javax.swing.JLabel();
        linhaA1E5 = new javax.swing.JLabel();
        linhaA2E1_E2 = new javax.swing.JLabel();
        linhaA2E2_E1 = new javax.swing.JLabel();
        linhaA2E2_A2E3 = new javax.swing.JLabel();
        linhaP3LadoLab = new javax.swing.JLabel();
        linhaA2E4_P3 = new javax.swing.JLabel();
        linhaQuadraFutebol = new javax.swing.JLabel();
        linhaGinasio = new javax.swing.JLabel();
        linhaGinasio_QuadraFutsal = new javax.swing.JLabel();
        linhaQuadraFutsal_Futebol = new javax.swing.JLabel();
        linhaQuadraTenis = new javax.swing.JLabel();
        linhaQ1_Q2 = new javax.swing.JLabel();
        linhaEntradaP1LadoFrente_LadoLateral = new javax.swing.JLabel();
        linhaP2_academia = new javax.swing.JLabel();
        linhaAcademiaLadoQuadra = new javax.swing.JLabel();
        linhaBiblioteca_Praca = new javax.swing.JLabel();
        linhaQuadraFutsal_A2E5 = new javax.swing.JLabel();
        linhaA2E5_P3 = new javax.swing.JLabel();
        linhaP3 = new javax.swing.JLabel();
        linhaA2E3_lab = new javax.swing.JLabel();
        Reiniciar = new javax.swing.JButton();
        linhaPraca_P1lateral = new javax.swing.JLabel();
        jlbImagemFundo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Mapa");
        setBackground(new java.awt.Color(255, 255, 255));
        setForeground(java.awt.Color.black);
        getContentPane().setLayout(null);

        jbPortaria2.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbPortaria2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbPortaria2.setText("E2");
        jbPortaria2.setToolTipText("");
        jbPortaria2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jbPortaria2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbPortaria2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbPortaria2.setIconTextGap(1);
        jbPortaria2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbPortaria2.setPreferredSize(new java.awt.Dimension(50, 22));
        jbPortaria2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbPortaria2ActionPerformed(evt);
            }
        });
        getContentPane().add(jbPortaria2);
        jbPortaria2.setBounds(570, 750, 50, 40);

        jbPortaria1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbPortaria1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbPortaria1.setText("E1");
        jbPortaria1.setToolTipText("");
        jbPortaria1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        jbPortaria1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbPortaria1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbPortaria1.setIconTextGap(1);
        jbPortaria1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbPortaria1.setPreferredSize(new java.awt.Dimension(50, 22));
        jbPortaria1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbPortaria1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbPortaria1);
        jbPortaria1.setBounds(180, 750, 50, 40);

        jbAcademico1Entrada2.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada2.setText("A1.2");
        jbAcademico1Entrada2.setToolTipText("");
        jbAcademico1Entrada2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada2.setIconTextGap(1);
        jbAcademico1Entrada2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada2ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada2);
        jbAcademico1Entrada2.setBounds(260, 650, 50, 30);

        jbAcademico1Entrada1.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada1.setText("A1.1");
        jbAcademico1Entrada1.setToolTipText("");
        jbAcademico1Entrada1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada1.setIconTextGap(1);
        jbAcademico1Entrada1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada1);
        jbAcademico1Entrada1.setBounds(190, 580, 50, 30);

        jbAuditorio.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbAuditorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAuditorio.setText("CC");
        jbAuditorio.setToolTipText("");
        jbAuditorio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255), 2));
        jbAuditorio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAuditorio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAuditorio.setIconTextGap(1);
        jbAuditorio.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAuditorio.setPreferredSize(new java.awt.Dimension(50, 22));
        jbAuditorio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAuditorioActionPerformed(evt);
            }
        });
        getContentPane().add(jbAuditorio);
        jbAuditorio.setBounds(690, 660, 50, 40);

        jbAcademico2Entrada6.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada6.setText("A2.6");
        jbAcademico2Entrada6.setToolTipText("");
        jbAcademico2Entrada6.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada6.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada6.setIconTextGap(1);
        jbAcademico2Entrada6.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada6ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada6);
        jbAcademico2Entrada6.setBounds(620, 320, 50, 30);

        jbCorredo.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbCorredo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbCorredo.setText("CD");
        jbCorredo.setToolTipText("");
        jbCorredo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 204, 204), 2));
        jbCorredo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbCorredo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbCorredo.setIconTextGap(1);
        jbCorredo.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbCorredo.setPreferredSize(new java.awt.Dimension(50, 22));
        jbCorredo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbCorredoActionPerformed(evt);
            }
        });
        getContentPane().add(jbCorredo);
        jbCorredo.setBounds(200, 400, 40, 30);

        jbGinasio.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbGinasio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbGinasio.setText("GS");
        jbGinasio.setToolTipText("");
        jbGinasio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        jbGinasio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbGinasio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbGinasio.setIconTextGap(1);
        jbGinasio.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbGinasio.setPreferredSize(new java.awt.Dimension(50, 22));
        jbGinasio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbGinasioActionPerformed(evt);
            }
        });
        getContentPane().add(jbGinasio);
        jbGinasio.setBounds(700, 270, 40, 30);

        jbDiretoria.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbDiretoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbDiretoria.setText("DT");
        jbDiretoria.setToolTipText("");
        jbDiretoria.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.gray, 2));
        jbDiretoria.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbDiretoria.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbDiretoria.setIconTextGap(1);
        jbDiretoria.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbDiretoria.setPreferredSize(new java.awt.Dimension(50, 22));
        jbDiretoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbDiretoriaActionPerformed(evt);
            }
        });
        getContentPane().add(jbDiretoria);
        jbDiretoria.setBounds(260, 330, 40, 30);

        jbPraca1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbPraca1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbPraca1.setText("PÇ");
        jbPraca1.setToolTipText("");
        jbPraca1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.green, 2));
        jbPraca1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbPraca1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbPraca1.setIconTextGap(1);
        jbPraca1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbPraca1.setPreferredSize(new java.awt.Dimension(50, 22));
        jbPraca1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbPraca1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbPraca1);
        jbPraca1.setBounds(110, 580, 40, 30);

        jbReitoria.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbReitoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbReitoria.setText("Re");
        jbReitoria.setToolTipText("");
        jbReitoria.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 204, 204), 2));
        jbReitoria.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbReitoria.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbReitoria.setIconTextGap(1);
        jbReitoria.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbReitoria.setPreferredSize(new java.awt.Dimension(50, 22));
        jbReitoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbReitoriaActionPerformed(evt);
            }
        });
        getContentPane().add(jbReitoria);
        jbReitoria.setBounds(50, 550, 40, 30);

        jbP1AlimentacaoEntradaDaFrente.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbP1AlimentacaoEntradaDaFrente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbP1AlimentacaoEntradaDaFrente.setText("P1");
        jbP1AlimentacaoEntradaDaFrente.setToolTipText("");
        jbP1AlimentacaoEntradaDaFrente.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        jbP1AlimentacaoEntradaDaFrente.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbP1AlimentacaoEntradaDaFrente.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbP1AlimentacaoEntradaDaFrente.setIconTextGap(1);
        jbP1AlimentacaoEntradaDaFrente.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbP1AlimentacaoEntradaDaFrente.setPreferredSize(new java.awt.Dimension(50, 22));
        jbP1AlimentacaoEntradaDaFrente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbP1AlimentacaoEntradaDaFrenteActionPerformed(evt);
            }
        });
        getContentPane().add(jbP1AlimentacaoEntradaDaFrente);
        jbP1AlimentacaoEntradaDaFrente.setBounds(80, 510, 40, 30);

        jbP1AlimentacaoEntradaLateral.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbP1AlimentacaoEntradaLateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbP1AlimentacaoEntradaLateral.setText("P1");
        jbP1AlimentacaoEntradaLateral.setToolTipText("");
        jbP1AlimentacaoEntradaLateral.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        jbP1AlimentacaoEntradaLateral.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbP1AlimentacaoEntradaLateral.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbP1AlimentacaoEntradaLateral.setIconTextGap(1);
        jbP1AlimentacaoEntradaLateral.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbP1AlimentacaoEntradaLateral.setPreferredSize(new java.awt.Dimension(50, 22));
        jbP1AlimentacaoEntradaLateral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbP1AlimentacaoEntradaLateralActionPerformed(evt);
            }
        });
        getContentPane().add(jbP1AlimentacaoEntradaLateral);
        jbP1AlimentacaoEntradaLateral.setBounds(150, 470, 40, 30);

        jbGastronomia.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbGastronomia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbGastronomia.setText("GM");
        jbGastronomia.setToolTipText("");
        jbGastronomia.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.magenta, 2));
        jbGastronomia.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbGastronomia.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbGastronomia.setIconTextGap(1);
        jbGastronomia.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbGastronomia.setPreferredSize(new java.awt.Dimension(50, 22));
        jbGastronomia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbGastronomiaActionPerformed(evt);
            }
        });
        getContentPane().add(jbGastronomia);
        jbGastronomia.setBounds(150, 360, 50, 30);

        jbBiblioteca.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbBiblioteca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbBiblioteca.setText("Bi");
        jbBiblioteca.setToolTipText("");
        jbBiblioteca.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.yellow, 2));
        jbBiblioteca.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbBiblioteca.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbBiblioteca.setIconTextGap(1);
        jbBiblioteca.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbBiblioteca.setPreferredSize(new java.awt.Dimension(50, 22));
        jbBiblioteca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbBibliotecaActionPerformed(evt);
            }
        });
        getContentPane().add(jbBiblioteca);
        jbBiblioteca.setBounds(100, 640, 40, 30);

        jbP2Alimentacao.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbP2Alimentacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbP2Alimentacao.setText("P2");
        jbP2Alimentacao.setToolTipText("");
        jbP2Alimentacao.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        jbP2Alimentacao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbP2Alimentacao.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbP2Alimentacao.setIconTextGap(1);
        jbP2Alimentacao.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbP2Alimentacao.setPreferredSize(new java.awt.Dimension(50, 22));
        jbP2Alimentacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbP2AlimentacaoActionPerformed(evt);
            }
        });
        getContentPane().add(jbP2Alimentacao);
        jbP2Alimentacao.setBounds(580, 390, 40, 30);

        jbAcademico1Entrada4.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada4.setText("A1.4");
        jbAcademico1Entrada4.setToolTipText("");
        jbAcademico1Entrada4.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada4.setIconTextGap(1);
        jbAcademico1Entrada4.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada4ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada4);
        jbAcademico1Entrada4.setBounds(470, 650, 50, 30);

        jbAcademia.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbAcademia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademia.setText("AC");
        jbAcademia.setToolTipText("");
        jbAcademia.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.cyan, 2));
        jbAcademia.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademia.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademia.setIconTextGap(1);
        jbAcademia.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademia.setPreferredSize(new java.awt.Dimension(50, 22));
        jbAcademia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademiaActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademia);
        jbAcademia.setBounds(630, 400, 40, 30);

        jbAcademico1Entrada5.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada5.setText("A1.5");
        jbAcademico1Entrada5.setToolTipText("");
        jbAcademico1Entrada5.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada5.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada5.setIconTextGap(1);
        jbAcademico1Entrada5.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada5ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada5);
        jbAcademico1Entrada5.setBounds(570, 600, 50, 30);

        jbAcademico1Entrada6.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada6.setText("A1.6");
        jbAcademico1Entrada6.setToolTipText("");
        jbAcademico1Entrada6.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada6.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada6.setIconTextGap(1);
        jbAcademico1Entrada6.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada6ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada6);
        jbAcademico1Entrada6.setBounds(570, 510, 50, 30);

        jbAcademico1Entrada7.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada7.setText("A1.7");
        jbAcademico1Entrada7.setToolTipText("");
        jbAcademico1Entrada7.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada7.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada7.setIconTextGap(1);
        jbAcademico1Entrada7.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada7ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada7);
        jbAcademico1Entrada7.setBounds(570, 450, 50, 30);

        jbAcademico2Entrada2.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada2.setText("A2.2");
        jbAcademico2Entrada2.setToolTipText("");
        jbAcademico2Entrada2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada2.setIconTextGap(1);
        jbAcademico2Entrada2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada2ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada2);
        jbAcademico2Entrada2.setBounds(330, 180, 50, 30);

        jbAcademico2Entrada3.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada3.setText("A2.3");
        jbAcademico2Entrada3.setToolTipText("");
        jbAcademico2Entrada3.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada3.setIconTextGap(1);
        jbAcademico2Entrada3.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada3ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada3);
        jbAcademico2Entrada3.setBounds(400, 180, 50, 30);

        jbP3AlimentacaoEntradaLateralQuadra.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbP3AlimentacaoEntradaLateralQuadra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbP3AlimentacaoEntradaLateralQuadra.setText("P3");
        jbP3AlimentacaoEntradaLateralQuadra.setToolTipText("");
        jbP3AlimentacaoEntradaLateralQuadra.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        jbP3AlimentacaoEntradaLateralQuadra.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbP3AlimentacaoEntradaLateralQuadra.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbP3AlimentacaoEntradaLateralQuadra.setIconTextGap(1);
        jbP3AlimentacaoEntradaLateralQuadra.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbP3AlimentacaoEntradaLateralQuadra.setPreferredSize(new java.awt.Dimension(50, 22));
        jbP3AlimentacaoEntradaLateralQuadra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbP3AlimentacaoEntradaLateralQuadraActionPerformed(evt);
            }
        });
        getContentPane().add(jbP3AlimentacaoEntradaLateralQuadra);
        jbP3AlimentacaoEntradaLateralQuadra.setBounds(600, 130, 40, 30);

        jbAcademico1Entrada3.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico1Entrada3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico1Entrada3.setText("A1.3");
        jbAcademico1Entrada3.setToolTipText("");
        jbAcademico1Entrada3.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        jbAcademico1Entrada3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico1Entrada3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico1Entrada3.setIconTextGap(1);
        jbAcademico1Entrada3.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico1Entrada3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico1Entrada3ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico1Entrada3);
        jbAcademico1Entrada3.setBounds(370, 650, 50, 30);

        jbAcademico2Entrada5.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada5.setText("A2.5");
        jbAcademico2Entrada5.setToolTipText("");
        jbAcademico2Entrada5.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada5.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada5.setIconTextGap(1);
        jbAcademico2Entrada5.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada5ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada5);
        jbAcademico2Entrada5.setBounds(620, 210, 50, 30);

        jbPracaEntreAcademico1e2.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbPracaEntreAcademico1e2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbPracaEntreAcademico1e2.setText("PÇ");
        jbPracaEntreAcademico1e2.setToolTipText("");
        jbPracaEntreAcademico1e2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.green, 2));
        jbPracaEntreAcademico1e2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbPracaEntreAcademico1e2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbPracaEntreAcademico1e2.setIconTextGap(1);
        jbPracaEntreAcademico1e2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbPracaEntreAcademico1e2.setPreferredSize(new java.awt.Dimension(50, 22));
        jbPracaEntreAcademico1e2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbPracaEntreAcademico1e2ActionPerformed(evt);
            }
        });
        getContentPane().add(jbPracaEntreAcademico1e2);
        jbPracaEntreAcademico1e2.setBounds(420, 380, 40, 30);

        jbP3AlimentacaoEntradaLateralLaboratorio.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbP3AlimentacaoEntradaLateralLaboratorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbP3AlimentacaoEntradaLateralLaboratorio.setText("P3");
        jbP3AlimentacaoEntradaLateralLaboratorio.setToolTipText("");
        jbP3AlimentacaoEntradaLateralLaboratorio.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        jbP3AlimentacaoEntradaLateralLaboratorio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbP3AlimentacaoEntradaLateralLaboratorio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbP3AlimentacaoEntradaLateralLaboratorio.setIconTextGap(1);
        jbP3AlimentacaoEntradaLateralLaboratorio.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbP3AlimentacaoEntradaLateralLaboratorio.setPreferredSize(new java.awt.Dimension(50, 22));
        jbP3AlimentacaoEntradaLateralLaboratorio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbP3AlimentacaoEntradaLateralLaboratorioActionPerformed(evt);
            }
        });
        getContentPane().add(jbP3AlimentacaoEntradaLateralLaboratorio);
        jbP3AlimentacaoEntradaLateralLaboratorio.setBounds(490, 140, 40, 30);

        jbAcademico2Entrada1.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada1.setText("A2.1");
        jbAcademico2Entrada1.setToolTipText("");
        jbAcademico2Entrada1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada1.setIconTextGap(1);
        jbAcademico2Entrada1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada1);
        jbAcademico2Entrada1.setBounds(270, 240, 50, 30);

        jbTeletubies.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbTeletubies.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbTeletubies.setText("TB");
        jbTeletubies.setToolTipText("");
        jbTeletubies.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 0), 2));
        jbTeletubies.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbTeletubies.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbTeletubies.setIconTextGap(1);
        jbTeletubies.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbTeletubies.setPreferredSize(new java.awt.Dimension(50, 22));
        jbTeletubies.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbTeletubiesActionPerformed(evt);
            }
        });
        getContentPane().add(jbTeletubies);
        jbTeletubies.setBounds(510, 0, 40, 30);

        jbQuadraSociety1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbQuadraSociety1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbQuadraSociety1.setText("QF");
        jbQuadraSociety1.setToolTipText("");
        jbQuadraSociety1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 204), 2));
        jbQuadraSociety1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbQuadraSociety1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbQuadraSociety1.setIconTextGap(1);
        jbQuadraSociety1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbQuadraSociety1.setPreferredSize(new java.awt.Dimension(50, 22));
        jbQuadraSociety1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbQuadraSociety1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbQuadraSociety1);
        jbQuadraSociety1.setBounds(720, 140, 40, 30);

        jbQuadraSociety2.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbQuadraSociety2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbQuadraSociety2.setText("QF");
        jbQuadraSociety2.setToolTipText("");
        jbQuadraSociety2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(51, 255, 204), 2));
        jbQuadraSociety2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbQuadraSociety2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbQuadraSociety2.setIconTextGap(1);
        jbQuadraSociety2.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbQuadraSociety2.setPreferredSize(new java.awt.Dimension(50, 22));
        jbQuadraSociety2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbQuadraSociety2ActionPerformed(evt);
            }
        });
        getContentPane().add(jbQuadraSociety2);
        jbQuadraSociety2.setBounds(700, 40, 40, 30);

        jbAcademico2Entrada4.setFont(new java.awt.Font("Arial Black", 0, 10)); // NOI18N
        jbAcademico2Entrada4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbAcademico2Entrada4.setText("A2.4");
        jbAcademico2Entrada4.setToolTipText("");
        jbAcademico2Entrada4.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        jbAcademico2Entrada4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbAcademico2Entrada4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbAcademico2Entrada4.setIconTextGap(1);
        jbAcademico2Entrada4.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbAcademico2Entrada4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcademico2Entrada4ActionPerformed(evt);
            }
        });
        getContentPane().add(jbAcademico2Entrada4);
        jbAcademico2Entrada4.setBounds(530, 170, 50, 30);

        jbLabDesign1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbLabDesign1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbLabDesign1.setText("LD");
        jbLabDesign1.setToolTipText("");
        jbLabDesign1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 0, 153), 2));
        jbLabDesign1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbLabDesign1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbLabDesign1.setIconTextGap(1);
        jbLabDesign1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbLabDesign1.setPreferredSize(new java.awt.Dimension(50, 22));
        jbLabDesign1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbLabDesign1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbLabDesign1);
        jbLabDesign1.setBounds(410, 120, 40, 30);

        jbQuadraFutsal.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbQuadraFutsal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbQuadraFutsal.setText("QF");
        jbQuadraFutsal.setToolTipText("");
        jbQuadraFutsal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        jbQuadraFutsal.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbQuadraFutsal.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbQuadraFutsal.setIconTextGap(1);
        jbQuadraFutsal.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbQuadraFutsal.setPreferredSize(new java.awt.Dimension(50, 22));
        jbQuadraFutsal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbQuadraFutsalActionPerformed(evt);
            }
        });
        getContentPane().add(jbQuadraFutsal);
        jbQuadraFutsal.setBounds(690, 190, 40, 30);

        jbQuadraTenis1.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        jbQuadraTenis1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/marcador.png"))); // NOI18N
        jbQuadraTenis1.setText("QT");
        jbQuadraTenis1.setToolTipText("");
        jbQuadraTenis1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        jbQuadraTenis1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jbQuadraTenis1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        jbQuadraTenis1.setIconTextGap(1);
        jbQuadraTenis1.setMargin(new java.awt.Insets(1, 1, 1, 1));
        jbQuadraTenis1.setPreferredSize(new java.awt.Dimension(50, 22));
        jbQuadraTenis1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbQuadraTenis1ActionPerformed(evt);
            }
        });
        getContentPane().add(jbQuadraTenis1);
        jbQuadraTenis1.setBounds(720, 10, 40, 30);

        jLabel5.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel5.setText("           CD: Corredo");
        jLabel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 153), 2));
        getContentPane().add(jLabel5);
        jLabel5.setBounds(940, 620, 210, 25);

        jLabel6.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel6.setText("           TB: Teletubies");
        jLabel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 0), 2));
        getContentPane().add(jLabel6);
        jLabel6.setBounds(940, 560, 210, 20);

        jLabel9.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel9.setText("       GM: Gastronomia");
        jLabel9.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.magenta, 2));
        getContentPane().add(jLabel9);
        jLabel9.setBounds(940, 230, 210, 25);

        jLabel11.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel11.setText("   GS: Ginasio Esportivo");
        jLabel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        getContentPane().add(jLabel11);
        jLabel11.setBounds(940, 500, 210, 25);

        jLabel12.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel12.setText("           DT: Diretoria");
        jLabel12.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.lightGray, 2));
        getContentPane().add(jLabel12);
        jLabel12.setBounds(940, 350, 210, 21);

        jLabel13.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel13.setText("QF: Quadras de futebol");
        jLabel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        getContentPane().add(jLabel13);
        jLabel13.setBounds(940, 440, 210, 25);

        jLabel17.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel17.setText("              PÇ: Praca ");
        jLabel17.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.green, 2));
        getContentPane().add(jLabel17);
        jLabel17.setBounds(940, 260, 210, 21);

        jLabel18.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel18.setText("          E1: Entrada 1");
        jLabel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        getContentPane().add(jLabel18);
        jLabel18.setBounds(940, 50, 210, 25);

        jLabel19.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel19.setText("             Re: Reitoria      ");
        jLabel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 204, 204), 2));
        getContentPane().add(jLabel19);
        jLabel19.setBounds(940, 590, 210, 25);

        jLabel20.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel20.setText("P2:  Praça alimentação 2");
        jLabel20.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        getContentPane().add(jLabel20);
        jLabel20.setBounds(940, 170, 210, 25);

        jLabel25.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel25.setText("A1:  Predido academico 1 ");
        jLabel25.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.orange, 2));
        getContentPane().add(jLabel25);
        jLabel25.setBounds(940, 290, 210, 25);

        jLabel26.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel26.setText("P3:  Praça alimentação 3");
        jLabel26.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        getContentPane().add(jLabel26);
        jLabel26.setBounds(940, 200, 210, 21);

        jLabel27.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel27.setText("         AC: Academia");
        jLabel27.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.cyan, 2));
        getContentPane().add(jLabel27);
        jLabel27.setBounds(940, 410, 210, 25);

        jLabel28.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel28.setText("CC: Centro  Convenções");
        jLabel28.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 255), 2));
        getContentPane().add(jLabel28);
        jLabel28.setBounds(940, 380, 210, 25);

        jLabel29.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel29.setText("QT: Quadras de tenis");
        jLabel29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 255, 204), 2));
        getContentPane().add(jLabel29);
        jLabel29.setBounds(940, 470, 210, 25);

        jLabel32.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel32.setText("P1: Praça alimentação 1");
        jLabel32.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.red, 2));
        getContentPane().add(jLabel32);
        jLabel32.setBounds(940, 140, 210, 25);

        jLabel33.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel33.setText("A2: Predio academico 2");
        jLabel33.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.blue, 2));
        getContentPane().add(jLabel33);
        jLabel33.setBounds(940, 320, 210, 25);

        jLabel34.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel34.setText("          Bi:  Biblioteca");
        jLabel34.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.yellow, 2));
        getContentPane().add(jLabel34);
        jLabel34.setBounds(940, 110, 210, 25);

        jLabel35.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel35.setText("          E2: Entrada 2");
        jLabel35.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        getContentPane().add(jLabel35);
        jLabel35.setBounds(940, 80, 210, 25);

        jLabel38.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        jLabel38.setText(" LD: Laboratorio design");
        jLabel38.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(153, 0, 153), 2));
        getContentPane().add(jLabel38);
        jLabel38.setBounds(940, 530, 210, 20);

        jlbSelecioneDestino.setVisible(false);
        jlbSelecioneDestino.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jlbSelecioneDestino.setText("Selecione seu destino:");
        getContentPane().add(jlbSelecioneDestino);
        jlbSelecioneDestino.setBounds(10, 100, 250, 30);

        jlbSelecioneAtual.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jlbSelecioneAtual.setText("Selecione sua localização:");
        getContentPane().add(jlbSelecioneAtual);
        jlbSelecioneAtual.setBounds(10, 20, 250, 40);

        jblLocalizaoDestino.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jblLocalizaoDestino.setText("Localização:");
        jblLocalizaoDestino.setToolTipText("");
        jblLocalizaoDestino.setVisible(false);
        jblLocalizaoDestino.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(jblLocalizaoDestino);
        jblLocalizaoDestino.setBounds(10, 140, 280, 30);

        jblLocalizaoAtual.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jblLocalizaoAtual.setText("Localização:");
        jblLocalizaoAtual.setToolTipText("");
        jblLocalizaoAtual.setVisible(false);
        jblLocalizaoAtual.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(jblLocalizaoAtual);
        jblLocalizaoAtual.setBounds(10, 60, 310, 30);

        linhaDiretoria_A2E1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaDiretoria_A2E1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaDiretoria_A2E1.setFocusCycleRoot(true);
        linhaDiretoria_A2E1.setVisible(false);
        linhaDiretoria_A2E1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaDiretoria_A2E1);
        linhaDiretoria_A2E1.setBounds(260, 250, 90, 80);

        linhaPortaria1Portaria2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPortaria1Portaria2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaPortaria1Portaria2.setVisible(false);
        linhaPortaria1Portaria2.setFocusCycleRoot(true);
        linhaPortaria1Portaria2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaPortaria1Portaria2);
        linhaPortaria1Portaria2.setBounds(260, 760, 130, 20);

        linha2Portaria1Portaria2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linha2Portaria1Portaria2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linha2Portaria1Portaria2.setVisible(false);
        linha2Portaria1Portaria2.setFocusCycleRoot(true);
        linha2Portaria1Portaria2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linha2Portaria1Portaria2);
        linha2Portaria1Portaria2.setBounds(410, 760, 130, 20);

        linhaEntrada2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaEntrada2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaEntrada2.setVisible(false);
        linhaEntrada2.setFocusCycleRoot(true);
        linhaEntrada2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaEntrada2);
        linhaEntrada2.setBounds(570, 670, 90, 80);

        linhaAuditorio.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaAuditorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaAuditorio.setVisible(false);
        linhaAuditorio.setFocusCycleRoot(true);
        linhaAuditorio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaAuditorio);
        linhaAuditorio.setBounds(600, 670, 90, 10);

        linhaA1E5_A1E6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E5_A1E6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E5_A1E6.setFocusCycleRoot(true);
        linhaA1E5_A1E6.setVisible(false);
        linhaA1E5_A1E6.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E5_A1E6);
        linhaA1E5_A1E6.setBounds(570, 550, 90, 40);

        linhaA1E6_A1E7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E6_A1E7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E6_A1E7.setFocusCycleRoot(true);
        linhaA1E6_A1E7.setVisible(false);
        linhaA1E6_A1E7.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E6_A1E7);
        linhaA1E6_A1E7.setBounds(570, 480, 90, 30);

        linhaA1E7_P2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E7_P2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E7_P2.setFocusCycleRoot(true);
        linhaA1E7_P2.setVisible(false);
        linhaA1E7_P2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E7_P2);
        linhaA1E7_P2.setBounds(570, 410, 90, 50);

        linhaA1E7_Academia.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E7_Academia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E7_Academia.setFocusCycleRoot(true);
        linhaA1E7_Academia.setVisible(false);
        linhaA1E7_Academia.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E7_Academia);
        linhaA1E7_Academia.setBounds(630, 430, 80, 50);

        linhaAcademia_A2E6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaAcademia_A2E6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaAcademia_A2E6.setFocusCycleRoot(true);
        linhaAcademia_A2E6.setVisible(false);
        linhaAcademia_A2E6.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaAcademia_A2E6);
        linhaAcademia_A2E6.setBounds(620, 350, 90, 40);

        linhaA2E6_A2E5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E6_A2E5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA2E6_A2E5.setFocusCycleRoot(true);
        linhaA2E6_A2E5.setVisible(false);
        linhaA2E6_A2E5.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E6_A2E5);
        linhaA2E6_A2E5.setBounds(620, 220, 90, 100);

        linhaA1E1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E1.setFocusCycleRoot(true);
        linhaA1E1.setVisible(false);
        linhaA1E1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E1);
        linhaA1E1.setBounds(180, 490, 90, 100);

        linha2A1E1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linha2A1E1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linha2A1E1.setFocusCycleRoot(true);
        linha2A1E1.setVisible(false);
        linha2A1E1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linha2A1E1);
        linha2A1E1.setBounds(180, 610, 90, 40);

        linhaDiretoria.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaDiretoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaDiretoria.setFocusCycleRoot(true);
        linhaDiretoria.setVisible(false);
        linhaDiretoria.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaDiretoria);
        linhaDiretoria.setBounds(260, 340, 80, 80);

        linhaBiblioteca.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaBiblioteca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaBiblioteca.setVisible(false);
        linhaBiblioteca.setFocusCycleRoot(true);
        linhaBiblioteca.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaBiblioteca);
        linhaBiblioteca.setBounds(130, 640, 80, 30);

        linhaBiblioteca_Reitoria.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaBiblioteca_Reitoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaBiblioteca_Reitoria.setFocusCycleRoot(true);
        linhaBiblioteca_Reitoria.setVisible(false);
        linhaBiblioteca_Reitoria.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaBiblioteca_Reitoria);
        linhaBiblioteca_Reitoria.setBounds(50, 560, 90, 90);

        linhaCorredor_P1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaCorredor_P1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaCorredor_P1.setFocusCycleRoot(true);
        linhaCorredor_P1.setVisible(false);
        linhaCorredor_P1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaCorredor_P1);
        linhaCorredor_P1.setBounds(180, 430, 90, 60);

        linhaCorredor_DT.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaCorredor_DT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaCorredor_DT.setFocusCycleRoot(true);
        linhaCorredor_DT.setVisible(false);
        linhaCorredor_DT.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaCorredor_DT);
        linhaCorredor_DT.setBounds(230, 410, 40, 20);

        linhaPracaEntreA1eA2LadoCorredo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPracaEntreA1eA2LadoCorredo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaPracaEntreA1eA2LadoCorredo.setFocusCycleRoot(true);
        linhaPracaEntreA1eA2LadoCorredo.setVisible(false);
        linhaPracaEntreA1eA2LadoCorredo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaPracaEntreA1eA2LadoCorredo);
        linhaPracaEntreA1eA2LadoCorredo.setBounds(290, 390, 130, 30);

        linhaPracaEntreA1eA2_P2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPracaEntreA1eA2_P2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaPracaEntreA1eA2_P2.setFocusCycleRoot(true);
        linhaPracaEntreA1eA2_P2.setVisible(false);
        linhaPracaEntreA1eA2_P2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaPracaEntreA1eA2_P2);
        linhaPracaEntreA1eA2_P2.setBounds(450, 390, 130, 30);

        linhaGastronomia.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaGastronomia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaGastronomia.setFocusCycleRoot(true);
        linhaGastronomia.setVisible(false);
        linhaGastronomia.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaGastronomia);
        linhaGastronomia.setBounds(180, 370, 90, 40);

        linhaA2E4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA2E4.setFocusCycleRoot(true);
        linhaA2E4.setVisible(false);
        linhaA2E4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E4);
        linhaA2E4.setBounds(560, 170, 90, 20);

        linhaP3_Teletubies.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaP3_Teletubies.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaP3_Teletubies.setFocusCycleRoot(true);
        linhaP3_Teletubies.setVisible(false);
        linhaP3_Teletubies.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaP3_Teletubies);
        linhaP3_Teletubies.setBounds(490, 20, 90, 130);

        linhaTeletubies.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaTeletubies.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaTeletubies.setFocusCycleRoot(true);
        linhaTeletubies.setVisible(false);
        linhaTeletubies.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaTeletubies);
        linhaTeletubies.setBounds(530, 40, 120, 30);

        linhaP3LadoQuadra.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaP3LadoQuadra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaP3LadoQuadra.setFocusCycleRoot(true);
        linhaP3LadoQuadra.setVisible(false);
        linhaP3LadoQuadra.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaP3LadoQuadra);
        linhaP3LadoQuadra.setBounds(620, 60, 90, 90);

        linhaEntrada1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaEntrada1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaEntrada1.setFocusCycleRoot(true);
        linhaEntrada1.setVisible(false);
        linhaEntrada1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaEntrada1);
        linhaEntrada1.setBounds(180, 670, 90, 90);

        linhaReitoria_P1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaReitoria_P1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaReitoria_P1.setFocusCycleRoot(true);
        linhaReitoria_P1.setVisible(false);
        linhaReitoria_P1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaReitoria_P1);
        linhaReitoria_P1.setBounds(90, 540, 70, 30);

        linhaPraca_Reitoria.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPraca_Reitoria.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaPraca_Reitoria.setFocusCycleRoot(true);
        linhaPraca_Reitoria.setVisible(false);
        linhaPraca_Reitoria.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaPraca_Reitoria);
        linhaPraca_Reitoria.setBounds(100, 550, 40, 30);

        linhaPraca_A1E1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPraca_A1E1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaPraca_A1E1.setFocusCycleRoot(true);
        linhaPraca_A1E1.setVisible(false);
        linhaPraca_A1E1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaPraca_A1E1);
        linhaPraca_A1E1.setBounds(150, 580, 40, 20);

        linhaA1E2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA1E2.setFocusCycleRoot(true);
        linhaA1E2.setVisible(false);
        linhaA1E2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E2);
        linhaA1E2.setBounds(220, 650, 40, 20);

        linhaA1E2_A1E3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E2_A1E3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA1E2_A1E3.setFocusCycleRoot(true);
        linhaA1E2_A1E3.setVisible(false);
        linhaA1E2_A1E3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E2_A1E3);
        linhaA1E2_A1E3.setBounds(320, 650, 40, 20);

        linhaA1E3_A1E4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E3_A1E4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA1E3_A1E4.setFocusCycleRoot(true);
        linhaA1E3_A1E4.setVisible(false);
        linhaA1E3_A1E4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E3_A1E4);
        linhaA1E3_A1E4.setBounds(420, 650, 40, 20);

        linhaA1E4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA1E4.setFocusCycleRoot(true);
        linhaA1E4.setVisible(false);
        linhaA1E4.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E4);
        linhaA1E4.setBounds(530, 650, 40, 20);

        linhaA1E5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA1E5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA1E5.setFocusCycleRoot(true);
        linhaA1E5.setVisible(false);
        linhaA1E5.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA1E5);
        linhaA1E5.setBounds(570, 620, 90, 40);

        linhaA2E1_E2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E1_E2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA2E1_E2.setFocusCycleRoot(true);
        linhaA2E1_E2.setVisible(false);
        linhaA2E1_E2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E1_E2);
        linhaA2E1_E2.setBounds(280, 170, 90, 90);

        linhaA2E2_E1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E2_E1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA2E2_E1.setFocusCycleRoot(true);
        linhaA2E2_E1.setVisible(false);
        linhaA2E2_E1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E2_E1);
        linhaA2E2_E1.setBounds(310, 160, 40, 20);

        linhaA2E2_A2E3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E2_A2E3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA2E2_A2E3.setFocusCycleRoot(true);
        linhaA2E2_A2E3.setVisible(false);
        linhaA2E2_A2E3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E2_A2E3);
        linhaA2E2_A2E3.setBounds(340, 160, 90, 20);

        linhaP3LadoLab.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaP3LadoLab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaP3LadoLab.setFocusCycleRoot(true);
        linhaP3LadoLab.setVisible(false);
        linhaP3LadoLab.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaP3LadoLab);
        linhaP3LadoLab.setBounds(430, 150, 80, 20);

        linhaA2E4_P3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E4_P3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaA2E4_P3.setFocusCycleRoot(true);
        linhaA2E4_P3.setVisible(false);
        linhaA2E4_P3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E4_P3);
        linhaA2E4_P3.setBounds(510, 170, 30, 20);

        linhaQuadraFutebol.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaQuadraFutebol.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaQuadraFutebol.setFocusCycleRoot(true);
        linhaQuadraFutebol.setVisible(false);
        linhaQuadraFutebol.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaQuadraFutebol);
        linhaQuadraFutebol.setBounds(640, 170, 90, 20);

        linhaGinasio.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaGinasio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaGinasio.setFocusCycleRoot(true);
        linhaGinasio.setVisible(false);
        linhaGinasio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaGinasio);
        linhaGinasio.setBounds(650, 250, 80, 20);

        linhaGinasio_QuadraFutsal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaGinasio_QuadraFutsal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaGinasio_QuadraFutsal.setFocusCycleRoot(true);
        linhaGinasio_QuadraFutsal.setVisible(false);
        linhaGinasio_QuadraFutsal.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaGinasio_QuadraFutsal);
        linhaGinasio_QuadraFutsal.setBounds(710, 190, 80, 80);

        linhaQuadraFutsal_Futebol.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaQuadraFutsal_Futebol.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaQuadraFutsal_Futebol.setFocusCycleRoot(true);
        linhaQuadraFutsal_Futebol.setVisible(false);
        linhaQuadraFutsal_Futebol.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaQuadraFutsal_Futebol);
        linhaQuadraFutsal_Futebol.setBounds(710, 170, 90, 30);

        linhaQuadraTenis.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaQuadraTenis.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaQuadraTenis.setFocusCycleRoot(true);
        linhaQuadraTenis.setVisible(false);
        linhaQuadraTenis.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaQuadraTenis);
        linhaQuadraTenis.setBounds(650, 20, 70, 20);

        linhaQ1_Q2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaQ1_Q2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaQ1_Q2.setFocusCycleRoot(true);
        linhaQ1_Q2.setVisible(false);
        linhaQ1_Q2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaQ1_Q2);
        linhaQ1_Q2.setBounds(710, 70, 90, 80);

        linhaEntradaP1LadoFrente_LadoLateral.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaEntradaP1LadoFrente_LadoLateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaEntradaP1LadoFrente_LadoLateral.setFocusCycleRoot(true);
        linhaEntradaP1LadoFrente_LadoLateral.setVisible(false);
        linhaEntradaP1LadoFrente_LadoLateral.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaEntradaP1LadoFrente_LadoLateral);
        linhaEntradaP1LadoFrente_LadoLateral.setBounds(110, 490, 60, 30);

        linhaP2_academia.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaP2_academia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaP2_academia.setFocusCycleRoot(true);
        linhaP2_academia.setVisible(false);
        linhaP2_academia.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaP2_academia);
        linhaP2_academia.setBounds(600, 370, 40, 30);

        linhaAcademiaLadoQuadra.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaAcademiaLadoQuadra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaAcademiaLadoQuadra.setFocusCycleRoot(true);
        linhaAcademiaLadoQuadra.setVisible(false);
        linhaAcademiaLadoQuadra.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaAcademiaLadoQuadra);
        linhaAcademiaLadoQuadra.setBounds(630, 370, 80, 50);

        linhaBiblioteca_Praca.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaBiblioteca_Praca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaBiblioteca_Praca.setFocusCycleRoot(true);
        linhaBiblioteca_Praca.setVisible(false);
        linhaBiblioteca_Praca.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaBiblioteca_Praca);
        linhaBiblioteca_Praca.setBounds(110, 600, 90, 50);

        linhaQuadraFutsal_A2E5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaQuadraFutsal_A2E5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128Horizontal.png"))); // NOI18N
        linhaQuadraFutsal_A2E5.setFocusCycleRoot(true);
        linhaQuadraFutsal_A2E5.setVisible(false);
        linhaQuadraFutsal_A2E5.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaQuadraFutsal_A2E5);
        linhaQuadraFutsal_A2E5.setBounds(670, 210, 30, 10);

        linhaA2E5_P3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E5_P3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA2E5_P3.setFocusCycleRoot(true);
        linhaA2E5_P3.setVisible(false);
        linhaA2E5_P3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaA2E5_P3);
        linhaA2E5_P3.setBounds(630, 160, 80, 70);

        linhaP3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaP3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaP3.setFocusCycleRoot(true);
        linhaP3.setVisible(false);
        linhaP3.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        getContentPane().add(linhaP3);
        linhaP3.setBounds(630, 140, 80, 50);

        linhaA2E3_lab.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaA2E3_lab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaA2E3_lab.setFocusCycleRoot(true);
        linhaA2E3_lab.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        linhaA2E3_lab.setVisible(false);
        getContentPane().add(linhaA2E3_lab);
        linhaA2E3_lab.setBounds(400, 150, 90, 30);

        Reiniciar.setFont(new java.awt.Font("Arial Black", 0, 14)); // NOI18N
        Reiniciar.setText("Reiniciar");
        Reiniciar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 2));
        Reiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ReiniciarActionPerformed(evt);
            }
        });
        getContentPane().add(Reiniciar);
        Reiniciar.setBounds(940, 710, 210, 50);

        linhaPraca_P1lateral.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        linhaPraca_P1lateral.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/linha128vertical.png"))); // NOI18N
        linhaPraca_P1lateral.setFocusCycleRoot(true);
        linhaPraca_P1lateral.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        linhaPraca_P1lateral.setVisible(false);
        getContentPane().add(linhaPraca_P1lateral);
        linhaPraca_P1lateral.setBounds(160, 490, 90, 100);

        jlbImagemFundo.setBackground(new java.awt.Color(0, 0, 0));
        jlbImagemFundo.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jlbImagemFundo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Mapa/Mapa definitivo.jpg"))); // NOI18N
        jlbImagemFundo.setAutoscrolls(true);
        getContentPane().add(jlbImagemFundo);
        jlbImagemFundo.setBounds(0, -190, 950, 990);

        setSize(new java.awt.Dimension(1209, 821));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jbPortaria2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbPortaria2ActionPerformed
        selecionarLocalizacao(1, "Entrada 2");
    }//GEN-LAST:event_jbPortaria2ActionPerformed

    private void jbPortaria1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbPortaria1ActionPerformed

        selecionarLocalizacao(0, "Entrada 1");
    }//GEN-LAST:event_jbPortaria1ActionPerformed

    private void jbAuditorioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAuditorioActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(25, "Centro de Convenções");
    }//GEN-LAST:event_jbAuditorioActionPerformed

    private void jbAcademico2Entrada6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada6ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(24, "Academico 2 Entrada 6");
    }//GEN-LAST:event_jbAcademico2Entrada6ActionPerformed

    private void jbCorredoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbCorredoActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(16, "Corredo");
    }//GEN-LAST:event_jbCorredoActionPerformed

    private void jbAcademico1Entrada2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada2ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(8, "Academico 1 Entrada 2");
    }//GEN-LAST:event_jbAcademico1Entrada2ActionPerformed

    private void jbAcademico1Entrada1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(7, "Academico 1 Entrada 1");

    }//GEN-LAST:event_jbAcademico1Entrada1ActionPerformed

    private void jbGinasioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbGinasioActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(30, "Ginasio Esportivo");
    }//GEN-LAST:event_jbGinasioActionPerformed

    private void jbDiretoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbDiretoriaActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(17, "Coordenação");
    }//GEN-LAST:event_jbDiretoriaActionPerformed

    private void jbPraca1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbPraca1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(3, "Praça enfrente biblioteca");
    }//GEN-LAST:event_jbPraca1ActionPerformed

    private void jbReitoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbReitoriaActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(38, "Reitoria");
    }//GEN-LAST:event_jbReitoriaActionPerformed

    private void jbP1AlimentacaoEntradaDaFrenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbP1AlimentacaoEntradaDaFrenteActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(4, "Praça alimentação 1 Entrada da Frente");
    }//GEN-LAST:event_jbP1AlimentacaoEntradaDaFrenteActionPerformed

    private void jbP1AlimentacaoEntradaLateralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbP1AlimentacaoEntradaLateralActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(5, "Praça alimentação 1 Entrada Lateral");
    }//GEN-LAST:event_jbP1AlimentacaoEntradaLateralActionPerformed

    private void jbGastronomiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbGastronomiaActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(6, "Gastronomia");
    }//GEN-LAST:event_jbGastronomiaActionPerformed

    private void jbBibliotecaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbBibliotecaActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(2, "Biblioteca");
    }//GEN-LAST:event_jbBibliotecaActionPerformed

    private void jbP2AlimentacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbP2AlimentacaoActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(14, "Praça alimentação 2");
    }//GEN-LAST:event_jbP2AlimentacaoActionPerformed

    private void jbAcademico1Entrada4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada4ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(10, "Academico 1 Entrada 4");
    }//GEN-LAST:event_jbAcademico1Entrada4ActionPerformed

    private void jbAcademico1Entrada5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada5ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(11, "Academico 1 Entrada 5");
    }//GEN-LAST:event_jbAcademico1Entrada5ActionPerformed

    private void jbAcademiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademiaActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(15, "Academia");
    }//GEN-LAST:event_jbAcademiaActionPerformed

    private void jbAcademico1Entrada6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada6ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(12, "Academico 1 Entrada 6");
    }//GEN-LAST:event_jbAcademico1Entrada6ActionPerformed

    private void jbAcademico2Entrada2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada2ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(20, "Academico 2 Entrada 2");
    }//GEN-LAST:event_jbAcademico2Entrada2ActionPerformed

    private void jbAcademico1Entrada7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada7ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(13, "Academico 1 Entrada 7");
    }//GEN-LAST:event_jbAcademico1Entrada7ActionPerformed

    private void jbAcademico2Entrada3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada3ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(21, "Academico 2 Entrada 3");
    }//GEN-LAST:event_jbAcademico2Entrada3ActionPerformed

    private void jbAcademico1Entrada3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico1Entrada3ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(9, "Academico 1 Entrada 3");
    }//GEN-LAST:event_jbAcademico1Entrada3ActionPerformed

    private void jbAcademico2Entrada5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada5ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(23, "Academico 2 Entrada 5");
    }//GEN-LAST:event_jbAcademico2Entrada5ActionPerformed

    private void jbPracaEntreAcademico1e2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbPracaEntreAcademico1e2ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(18, "Praça entre Academico 1 e 2");
    }//GEN-LAST:event_jbPracaEntreAcademico1e2ActionPerformed

    private void jbP3AlimentacaoEntradaLateralLaboratorioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbP3AlimentacaoEntradaLateralLaboratorioActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(27, "Praça Alimentação 3 Entrada laboratorio");
    }//GEN-LAST:event_jbP3AlimentacaoEntradaLateralLaboratorioActionPerformed

    private void jbAcademico2Entrada1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(19, "Academico 2 Entrada 1");
    }//GEN-LAST:event_jbAcademico2Entrada1ActionPerformed

    private void jbTeletubiesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbTeletubiesActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(29, "Teletubies");
    }//GEN-LAST:event_jbTeletubiesActionPerformed

    private void jbQuadraSociety1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbQuadraSociety1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(32, "Quadra Society 1");
    }//GEN-LAST:event_jbQuadraSociety1ActionPerformed

    private void jbQuadraSociety2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbQuadraSociety2ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(33, "Quadra Society 2");
    }//GEN-LAST:event_jbQuadraSociety2ActionPerformed

    private void jbAcademico2Entrada4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcademico2Entrada4ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(22, "Academico 2 Entrada 4");
    }//GEN-LAST:event_jbAcademico2Entrada4ActionPerformed

    private void jbQuadraFutsalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbQuadraFutsalActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(31, "Quadra Futsal");
    }//GEN-LAST:event_jbQuadraFutsalActionPerformed

    private void jbQuadraTenis1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbQuadraTenis1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(34, "Quadra de Tenis 1");
    }//GEN-LAST:event_jbQuadraTenis1ActionPerformed

    private void jbP3AlimentacaoEntradaLateralQuadraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbP3AlimentacaoEntradaLateralQuadraActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(28, "Praça alimentação Entrada Lateral Quadra");
    }//GEN-LAST:event_jbP3AlimentacaoEntradaLateralQuadraActionPerformed

    private void jbLabDesign1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbLabDesign1ActionPerformed
        // TODO add your handling code here:
        selecionarLocalizacao(26, "Laboratorio de Design");
    }//GEN-LAST:event_jbLabDesign1ActionPerformed

    private void ReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReiniciarActionPerformed

        linhaDiretoria_A2E1.setVisible(false);
        linhaPortaria1Portaria2.setVisible(false);
        linha2Portaria1Portaria2.setVisible(false);
        linhaEntrada2.setVisible(false);
        linhaAuditorio.setVisible(false);
        linhaA1E5_A1E6.setVisible(false);
        linhaA1E6_A1E7.setVisible(false);
        linhaA1E7_P2.setVisible(false);
        linhaA1E7_Academia.setVisible(false);
        linhaAcademia_A2E6.setVisible(false);
        linhaA2E6_A2E5.setVisible(false);
        linhaA1E1.setVisible(false);
        linha2A1E1.setVisible(false);
        linhaDiretoria.setVisible(false);
        linhaBiblioteca.setVisible(false);
        linhaBiblioteca_Reitoria.setVisible(false);
        linhaCorredor_P1.setVisible(false);
        linhaCorredor_DT.setVisible(false);
        linhaPracaEntreA1eA2LadoCorredo.setVisible(false);
        linhaPracaEntreA1eA2_P2.setVisible(false);
        linhaGastronomia.setVisible(false);
        linhaA2E4.setVisible(false);
        linhaP3_Teletubies.setVisible(false);
        linhaTeletubies.setVisible(false);
        linhaP3LadoQuadra.setVisible(false);
        linhaEntrada1.setVisible(false);
        linhaReitoria_P1.setVisible(false);
        linhaPraca_Reitoria.setVisible(false);
        linhaPraca_A1E1.setVisible(false);
        linhaA1E2.setVisible(false);
        linhaA1E2_A1E3.setVisible(false);
        linhaA1E3_A1E4.setVisible(false);
        linhaA1E4.setVisible(false);
        linhaA1E5.setVisible(false);
        linhaA2E1_E2.setVisible(false);
        linhaA2E2_E1.setVisible(false);
        linhaA2E2_A2E3.setVisible(false);
        linhaP3LadoLab.setVisible(false);
        linhaA2E4_P3.setVisible(false);
        linhaQuadraFutebol.setVisible(false);
        linhaGinasio.setVisible(false);
        linhaGinasio_QuadraFutsal.setVisible(false);
        linhaQuadraFutsal_Futebol.setVisible(false);
        linhaQuadraTenis.setVisible(false);
        linhaQ1_Q2.setVisible(false);
        linhaEntradaP1LadoFrente_LadoLateral.setVisible(false);
        linhaP2_academia.setVisible(false);
        linhaAcademiaLadoQuadra.setVisible(false);
        linhaBiblioteca_Praca.setVisible(false);
        linhaQuadraFutsal_A2E5.setVisible(false);
        linhaA2E5_P3.setVisible(false);
        linhaP3.setVisible(false);
        linhaA2E3_lab.setVisible(false);
        jblLocalizaoAtual.setVisible(false);
        jlbSelecioneDestino.setVisible(false);
        jblLocalizaoDestino.setVisible(false);
        linhaPraca_P1lateral.setVisible(false);
        num = 0;
        origem = -1;
        destino = -1;


    }//GEN-LAST:event_ReiniciarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Mapa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Mapa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Mapa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Mapa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new Mapa().setVisible(true);
                } catch (Exception ex) {
                    Logger.getLogger(Mapa.class.getName()).log(Level.SEVERE, null, ex);
                }

            }
        });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Reiniciar;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JButton jbAcademia;
    private javax.swing.JButton jbAcademico1Entrada1;
    private javax.swing.JButton jbAcademico1Entrada2;
    private javax.swing.JButton jbAcademico1Entrada3;
    private javax.swing.JButton jbAcademico1Entrada4;
    private javax.swing.JButton jbAcademico1Entrada5;
    private javax.swing.JButton jbAcademico1Entrada6;
    private javax.swing.JButton jbAcademico1Entrada7;
    private javax.swing.JButton jbAcademico2Entrada1;
    private javax.swing.JButton jbAcademico2Entrada2;
    private javax.swing.JButton jbAcademico2Entrada3;
    private javax.swing.JButton jbAcademico2Entrada4;
    private javax.swing.JButton jbAcademico2Entrada5;
    private javax.swing.JButton jbAcademico2Entrada6;
    private javax.swing.JButton jbAuditorio;
    private javax.swing.JButton jbBiblioteca;
    private javax.swing.JButton jbCorredo;
    private javax.swing.JButton jbDiretoria;
    private javax.swing.JButton jbGastronomia;
    private javax.swing.JButton jbGinasio;
    private javax.swing.JButton jbLabDesign1;
    private javax.swing.JButton jbP1AlimentacaoEntradaDaFrente;
    private javax.swing.JButton jbP1AlimentacaoEntradaLateral;
    private javax.swing.JButton jbP2Alimentacao;
    private javax.swing.JButton jbP3AlimentacaoEntradaLateralLaboratorio;
    private javax.swing.JButton jbP3AlimentacaoEntradaLateralQuadra;
    private javax.swing.JButton jbPortaria1;
    private javax.swing.JButton jbPortaria2;
    private javax.swing.JButton jbPraca1;
    private javax.swing.JButton jbPracaEntreAcademico1e2;
    private javax.swing.JButton jbQuadraFutsal;
    private javax.swing.JButton jbQuadraSociety1;
    private javax.swing.JButton jbQuadraSociety2;
    private javax.swing.JButton jbQuadraTenis1;
    private javax.swing.JButton jbReitoria;
    private javax.swing.JButton jbTeletubies;
    private javax.swing.JLabel jblLocalizaoAtual;
    private javax.swing.JLabel jblLocalizaoDestino;
    private javax.swing.JLabel jlbImagemFundo;
    private javax.swing.JLabel jlbSelecioneAtual;
    private javax.swing.JLabel jlbSelecioneDestino;
    private javax.swing.JLabel linha2A1E1;
    private javax.swing.JLabel linha2Portaria1Portaria2;
    private javax.swing.JLabel linhaA1E1;
    private javax.swing.JLabel linhaA1E2;
    private javax.swing.JLabel linhaA1E2_A1E3;
    private javax.swing.JLabel linhaA1E3_A1E4;
    private javax.swing.JLabel linhaA1E4;
    private javax.swing.JLabel linhaA1E5;
    private javax.swing.JLabel linhaA1E5_A1E6;
    private javax.swing.JLabel linhaA1E6_A1E7;
    private javax.swing.JLabel linhaA1E7_Academia;
    private javax.swing.JLabel linhaA1E7_P2;
    private javax.swing.JLabel linhaA2E1_E2;
    private javax.swing.JLabel linhaA2E2_A2E3;
    private javax.swing.JLabel linhaA2E2_E1;
    private javax.swing.JLabel linhaA2E3_lab;
    private javax.swing.JLabel linhaA2E4;
    private javax.swing.JLabel linhaA2E4_P3;
    private javax.swing.JLabel linhaA2E5_P3;
    private javax.swing.JLabel linhaA2E6_A2E5;
    private javax.swing.JLabel linhaAcademiaLadoQuadra;
    private javax.swing.JLabel linhaAcademia_A2E6;
    private javax.swing.JLabel linhaAuditorio;
    private javax.swing.JLabel linhaBiblioteca;
    private javax.swing.JLabel linhaBiblioteca_Praca;
    private javax.swing.JLabel linhaBiblioteca_Reitoria;
    private javax.swing.JLabel linhaCorredor_DT;
    private javax.swing.JLabel linhaCorredor_P1;
    private javax.swing.JLabel linhaDiretoria;
    private javax.swing.JLabel linhaDiretoria_A2E1;
    private javax.swing.JLabel linhaEntrada1;
    private javax.swing.JLabel linhaEntrada2;
    private javax.swing.JLabel linhaEntradaP1LadoFrente_LadoLateral;
    private javax.swing.JLabel linhaGastronomia;
    private javax.swing.JLabel linhaGinasio;
    private javax.swing.JLabel linhaGinasio_QuadraFutsal;
    private javax.swing.JLabel linhaP2_academia;
    private javax.swing.JLabel linhaP3;
    private javax.swing.JLabel linhaP3LadoLab;
    private javax.swing.JLabel linhaP3LadoQuadra;
    private javax.swing.JLabel linhaP3_Teletubies;
    private javax.swing.JLabel linhaPortaria1Portaria2;
    private javax.swing.JLabel linhaPracaEntreA1eA2LadoCorredo;
    private javax.swing.JLabel linhaPracaEntreA1eA2_P2;
    private javax.swing.JLabel linhaPraca_A1E1;
    private javax.swing.JLabel linhaPraca_P1lateral;
    private javax.swing.JLabel linhaPraca_Reitoria;
    private javax.swing.JLabel linhaQ1_Q2;
    private javax.swing.JLabel linhaQuadraFutebol;
    private javax.swing.JLabel linhaQuadraFutsal_A2E5;
    private javax.swing.JLabel linhaQuadraFutsal_Futebol;
    private javax.swing.JLabel linhaQuadraTenis;
    private javax.swing.JLabel linhaReitoria_P1;
    private javax.swing.JLabel linhaTeletubies;
    // End of variables declaration//GEN-END:variables
}
