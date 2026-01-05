package Mapa;

import java.util.ArrayList;
import java.util.Collections;

public class Grafo {
    
    
    // Matriz de adjacência que representa o grafo
    private int vertices[][];

    
    // Construtor que inicializa a matriz de adjacência com o tamanho especificado
    public Grafo(final int Tamnhovertices) {
        this.vertices = new int[Tamnhovertices][Tamnhovertices];
    }

    
    // Método para criar uma aresta entre dois nós com um peso específico
    public void criarAresta(final int noOrigem, final int noDestino, final int peso) throws Exception {
        if (peso >= 1) { // Verifica se o peso é válido
            vertices[noOrigem][noDestino] = peso; // Define o peso da aresta na matriz
            vertices[noDestino][noOrigem] = peso; // A aresta é bidirecional
        } else {
            throw new Exception("O peso do no origem " + noOrigem + "para o no destino " + noDestino + " não pode ser negativo");
        }
    }
    
    // Método que retorna o custo (peso) da aresta entre dois nós
    public int getCusto(final int noOrigem, final int noDestino) {
        return vertices[noOrigem][noDestino]; // Retorna o valor do peso na matriz de adjacência
    }

    // Método que retorna o nó não visitado mais próximo com base nos custos acumulados
    public int noGetMaisProximo(int[] listaCustos, ArrayList<Integer> naoVisitado) {
        int minDistancia = Integer.MAX_VALUE; // Inicializa a menor distância como infinita
        int noProximo = 0; // Variável para armazenar o nó mais próximo

        for (Integer i : naoVisitado) { // Itera sobre os nós não visitados
            if (listaCustos[i] < minDistancia) { // Se a distância acumulada é menor que a mínima
                minDistancia = listaCustos[i]; // Atualiza a menor distância
                noProximo = i; // Atualiza o nó mais próximo
            }
        }
        return noProximo; // Retorna o nó mais próximo
    }

    // Método que retorna os vizinhos de um nó específico
    public ArrayList<Integer> getVizinhos(final int no) {
        ArrayList<Integer> vizinhos = new ArrayList<>(); // Lista para armazenar vizinhos

        for (int i = 0; i < vertices.length; i++) { // Itera sobre todos os nós
            if (vertices[no][i] > 0) { // Se existe uma aresta para o nó i
                vizinhos.add(i); // Adiciona o nó i à lista de vizinhos
            }
        }
        return vizinhos; // Retorna a lista de vizinhos
    }

    

// Método que encontra o caminho mínimo entre o nó de origem e o nó de destino
    public ArrayList<Integer> caminhoMin(final int noOrigem, final int noDestino) {

        int custo[] = new int[vertices.length]; // Array para armazenar o custo acumulado para chegar a cada nó
        int antecessor[] = new int[vertices.length]; // Array para armazenar o antecessor de cada nó no caminho
        ArrayList<Integer> naoVisitado = new ArrayList<>(); // Lista de nós que ainda não foram visitados

        custo[noOrigem] = 0; // O custo para chegar ao nó de origem é 0

        // Inicializa os custos e antecessores para todos os nós
        for (int i = 0; i < vertices.length; i++) {
            if (i != noOrigem) {
                custo[i] = Integer.MAX_VALUE; // Define o custo inicial dos outros nós como infinito
            }
            antecessor[i] = -1; // Inicializa o antecessor como -1 (sem antecessor)
            naoVisitado.add(i); // Adiciona todos os nós à lista de não visitados
        }

        // Enquanto houver nós não visitados
        while (!naoVisitado.isEmpty()) {
            // Obtém o nó não visitado mais próximo com base no custo acumulado
            int noMaisProximo = noGetMaisProximo(custo, naoVisitado);

            // Verifica se o nó mais próximo está na lista de não visitados antes de removê-lo
            if (naoVisitado.contains(noMaisProximo)) {
                naoVisitado.remove(Integer.valueOf(noMaisProximo)); // Remove o nó mais próximo da lista de não visitados
            }

            // Para cada vizinho do nó mais próximo
            for (Integer vizinhos : getVizinhos(noMaisProximo)) {
                // Calcula o custo total para chegar ao vizinho através do nó mais próximo
                int custoTotal = custo[noMaisProximo] + getCusto(noMaisProximo, vizinhos);
                // Se o custo total é menor do que o custo previamente conhecido para o vizinho
                if (custoTotal < custo[vizinhos]) {
                    custo[vizinhos] = custoTotal; // Atualiza o custo para o vizinho
                    antecessor[vizinhos] = noMaisProximo; // Atualiza o antecessor do vizinho
                }
            }

            // Se o nó mais próximo é o nó de destino, constrói e retorna o caminho
            if (noMaisProximo == noDestino) {
                return caminhoMaisProximo(antecessor, noMaisProximo); // Chama o método para construir o caminho
            }
        }

        // Se não houver caminho, retorna null
        return null;
    }

// Método que constrói o caminho mais curto a partir do array de antecessores
    public ArrayList<Integer> caminhoMaisProximo(final int antecessor[], int noMaisProximo) {
        ArrayList<Integer> caminho = new ArrayList<>(); // Lista para armazenar o caminho
        caminho.add(noMaisProximo); // Adiciona o nó de destino ao caminho

        // Enquanto houver um antecessor válido
        while (antecessor[noMaisProximo] != -1) {
            caminho.add(antecessor[noMaisProximo]); // Adiciona o antecessor ao caminho
            noMaisProximo = antecessor[noMaisProximo]; // Move para o antecessor
        }
        Collections.reverse(caminho); // Inverte a lista para obter o caminho do início ao fim
        return caminho; // Retorna o caminho encontrado
    }
}
