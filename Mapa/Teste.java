/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mapa;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author bruno
 */
public class Teste {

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
        "academico1 Entrada6", "academico1 Entrada7", "p2 Alimentacao", "academia", "corredo", "diretoria", "praca Entre Academico 1 e 2",
        "academico2 Entrada1", "academico2 Entrada2", "academico2 Entrada3", "academico2 Entrada4", "academico2 Entrada5", "academico2 Entrada6",
        "auditorio", "LabDesign", "p3 Alimentacao Entrada Lateral Laboratorio", "p3 Alimentacao Entrada Lateral Quadra", "teletubies", "ginasio",
        "quadra Futsal", "quadra Society1", "quadra Society2", "quadra Tenis1 ", "quadra Tenis2", "portaria3", "armazen ", "reitoria"};

    public static void main(String[] args) throws Exception {

        Scanner ler = new Scanner(System.in);
        Grafo mapa = new Grafo(39);

      // (Aresta)
            mapa.criarAresta(portaria1, academico1Entrada2, 62);//certo
            mapa.criarAresta(portaria1, biblioteca, 67);//certo
            mapa.criarAresta(portaria1, academico1Entrada1, 85);//certo
            mapa.criarAresta(biblioteca, reitoria, 46);//certo
            mapa.criarAresta(biblioteca, pracaP1, 33);//certo
            //mapa.criarAresta(biblioteca, p1AlimentacaoEntradaDaFrente, 2);
            mapa.criarAresta(biblioteca, academico1Entrada1, 67);//certo
            mapa.criarAresta(reitoria, p1AlimentacaoEntradaDaFrente, 27);//certo
            mapa.criarAresta(reitoria, pracaP1, 33);//certo
            mapa.criarAresta(p1AlimentacaoEntradaDaFrente, p1AlimentacaoEntradaDaFrente, 20);//certo
            mapa.criarAresta(pracaP1, p1AlimentacaoEntradaLateral, 51);//certo
            mapa.criarAresta(academico1Entrada1, p1AlimentacaoEntradaLateral, 42);//certo
            mapa.criarAresta(academico1Entrada1, pracaP1, 40);//certo
            mapa.criarAresta(academico1Entrada1, academico1Entrada2, 43);//certo
            mapa.criarAresta(p1AlimentacaoEntradaLateral, gastronomia, 50);//certo
            mapa.criarAresta(p1AlimentacaoEntradaLateral, corredo, 38);//certo
            mapa.criarAresta(gastronomia, corredo, 28);//certo
            mapa.criarAresta(corredo, pracaEntreAcademico1e2, 104);//certo
            mapa.criarAresta(corredo, diretoria, 45);//certo
            mapa.criarAresta(pracaEntreAcademico1e2, p2Alimentacao, 75);//certo
            // mapa.criarAresta(pracaEntreAcademico1e2, academico2Entrada6, 2);
            // mapa.criarAresta(pracaEntreAcademico1e2, academico1Entrada7, 2);
            mapa.criarAresta(p2Alimentacao, academia, 30);//certo
            mapa.criarAresta(p2Alimentacao, academico1Entrada7, 20);//certo
            mapa.criarAresta(academico1Entrada7, academico1Entrada6, 29);//certo
            mapa.criarAresta(p2Alimentacao, academico2Entrada6, 45);//certo
            mapa.criarAresta(academia, academico1Entrada7, 47);//certo
            mapa.criarAresta(academia, academico2Entrada6, 34);//certo
            mapa.criarAresta(academico1Entrada6, academico1Entrada5, 32);//certo
            mapa.criarAresta(academico1Entrada5, auditorio, 74);//certo
            mapa.criarAresta(academico1Entrada5, academico1Entrada4, 44);//certo
            mapa.criarAresta(academico1Entrada5, portaria2, 75);//certo
            mapa.criarAresta(academico1Entrada4, portaria2, 72);//certo
            mapa.criarAresta(auditorio, portaria2, 65);//certo
            mapa.criarAresta(academico1Entrada4, academico1Entrada3, 54);//certo
            mapa.criarAresta(academico1Entrada3, academico1Entrada2, 49);//certo
            mapa.criarAresta(portaria1, portaria2, 151);//certo
            mapa.criarAresta(academico2Entrada6, ginasio, 52);//certo
            mapa.criarAresta(academico2Entrada6, academico2Entrada5, 49);//certo
            mapa.criarAresta(academico2Entrada5, ginasio, 43);//certo
            mapa.criarAresta(quadraFutsal, ginasio, 18);//certo
            mapa.criarAresta(quadraFutsal, academico2Entrada5, 33);//certo
            mapa.criarAresta(quadraFutsal, quadraSociety1, 11);//certo
            mapa.criarAresta(quadraSociety1, quadraSociety2, 20);//certo
            mapa.criarAresta(quadraSociety2, quadraTenis1, 5);//nao tem no mapa
            mapa.criarAresta(quadraTenis1, quadraTenis2, 10);//nao tem no mapa
            mapa.criarAresta(quadraTenis2, portaria3, 60);//nao tem no mapa
            mapa.criarAresta(quadraTenis2, armazen, 50);//nao tem no mapa
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, armazen, 120);//nao tem no mapa
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, academico2Entrada5, 42);//certo
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, academico2Entrada4, 41);//certo
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraSociety1, 47);//certo
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraTenis1, 71);//certo
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, quadraFutsal, 58);//certo
            mapa.criarAresta(academico2Entrada4, academico2Entrada5, 45);//certo
            mapa.criarAresta(academico2Entrada2, academico2Entrada3, 37);//certo
           // mapa.criarAresta(academico2Entrada4, academico2Entrada3, 54);
            mapa.criarAresta(academico2Entrada4, p3AlimentacaoEntradaLateralLaboratorio, 26);//certo
            //mapa.criarAresta(academico2Entrada4, LabDesign, 2);
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, LabDesign, 39);//certo
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, teletubies, 55);//certo
            mapa.criarAresta(armazen, teletubies, 99);//nao tem no mapa
            mapa.criarAresta(p3AlimentacaoEntradaLateralQuadra, teletubies, 71);//certo
            mapa.criarAresta(quadraSociety2, teletubies, 102);//certo
            mapa.criarAresta(quadraTenis1, teletubies, 102);//certo
            mapa.criarAresta(quadraTenis2, teletubies, 104);//nao tem no mapa
            mapa.criarAresta(p3AlimentacaoEntradaLateralLaboratorio, academico2Entrada3, 45);//certo
            mapa.criarAresta(academico2Entrada3, LabDesign, 31);//certo
            mapa.criarAresta(academico2Entrada2, academico2Entrada1, 38);//certo
            mapa.criarAresta(academico2Entrada1, diretoria, 37);//certo
            mapa.criarAresta(armazen, portaria3, 74);//nao tem no mapa

        int origem, destino;
        System.out.println("informe a origem:");
        origem = ler.nextInt();

        System.out.println("informe o destino:");
        destino = ler.nextInt();

        List<Integer> caminho = mapa.caminhoMin(origem, destino);
        for (int i = 0; i < caminho.size(); i++) {
            System.out.print(nomeLocalizacao[caminho.get(i)]);
            if (i < caminho.size() - 1) {
                System.out.print(" => ");
            }
        }
        System.out.println(); // Para passar para a próxima linha após imprimir o caminho

    }
}
