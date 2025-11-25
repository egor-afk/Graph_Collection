package Graph;

import java.awt.*;
import java.util.List;

public class Main {

    public static void main(String[] args){
        Graph graph = new Graph();
        Vertex<Integer> vertex1 = new Vertex<>(1);
        Vertex<Integer> vertex2 = new Vertex<>(2);
        Vertex<Integer> vertex3 = new Vertex<>(3);
        Vertex<Integer> vertex4 = new Vertex<>(4);
        Vertex<Integer> vertex5 = new Vertex<>(5);

        System.out.println("Добавление вершин");
        graph.addVertex(vertex1);
        graph.addVertex(vertex2);
        graph.addVertex(vertex3);
        graph.addVertex(vertex5);
        graph.addVertex(vertex1);
        graph.addVertex(null);

        System.out.println("\nДобавление ребер");
        graph.addEdge(vertex1, vertex2, 1);
        graph.addEdge(vertex1, vertex3, 2);
        graph.addEdge(vertex2, vertex3, 6);
        graph.addEdge(vertex1, vertex4, 3);
        graph.addEdge(vertex1, vertex1, 4);
        graph.addEdge(vertex1, vertex2, 1);

        System.out.println("\nУдаление вершин");
        graph.removeVertex(vertex1);
        graph.removeVertex(vertex4);
        graph.removeVertex(null);
        graph.removeVertex(vertex1);

        graph.addVertex(vertex1);
        graph.addEdge(vertex1, vertex2, 2);
        graph.addEdge(vertex1, vertex3, 3);

        System.out.println("\nУдаление ребер");
        graph.removeEdge(vertex1, vertex2);
        graph.removeEdge(vertex2, vertex4);
        graph.removeEdge(vertex1, vertex2);
        graph.removeEdge(vertex2, vertex3);

        graph.addEdge(vertex1, vertex2, 2);
        graph.addEdge(vertex2, vertex3, 3);

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent1 = graph.getAdjacent(vertex1);
        for(int i = 0; i < adjacent1.size(); i++){
            System.out.print(adjacent1.get(i).getNumber() + " ");
        }

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent2 = graph.getAdjacent(vertex5);

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent3 = graph.getAdjacent(vertex4);

        System.out.println("\nDFS");
        graph.dfs(vertex1);
        System.out.println("\nDFS");
        graph.dfs(vertex5);
        System.out.println("\nDFS");
        graph.dfs(vertex4);

        System.out.println("\nBFS");
        graph.bfs(vertex1);
        System.out.println("\nBFS");
        graph.bfs(vertex5);
        System.out.println("\nBFS");
        graph.bfs(vertex4);

        System.out.println("\nГраф из одной вершины");
        Graph graph1 = new Graph();
        graph1.addVertex(vertex1);
        System.out.println("Вывод смежных вершин");
        List<Vertex<?>> adjacent4 = graph1.getAdjacent(vertex1);
        System.out.println("\nDFS");
        graph1.dfs(vertex1);
        System.out.println("\nBFS");
        graph1.bfs(vertex1);

        System.out.println("\n\nПолный граф");
        Graph graph2 = new Graph();
        graph2.addVertex(vertex1);
        graph2.addVertex(vertex2);
        graph2.addVertex(vertex3);
        graph2.addVertex(vertex4);

        graph2.addEdge(vertex1, vertex2, 1);
        graph2.addEdge(vertex1, vertex3, 1);
        graph2.addEdge(vertex1, vertex4, 1);
        graph2.addEdge(vertex2, vertex1, 1);
        graph2.addEdge(vertex2, vertex3, 1);
        graph2.addEdge(vertex2, vertex4, 1);
        graph2.addEdge(vertex3, vertex1, 1);
        graph2.addEdge(vertex3, vertex2, 1);
        graph2.addEdge(vertex3, vertex4, 1);
        graph2.addEdge(vertex4, vertex1, 1);
        graph2.addEdge(vertex4, vertex2, 1);
        graph2.addEdge(vertex4, vertex3, 1);

        System.out.println("Вывод смежных вершин");
        List<Vertex<?>> adjacent5 = graph2.getAdjacent(vertex1);
        for(int i = 0; i < adjacent5.size(); i++){
            System.out.print(adjacent5.get(i).getNumber() + " ");
        }
        System.out.println("\nDFS");
        graph2.dfs(vertex1);
        System.out.println("\nBFS");
        graph2.bfs(vertex1);

        System.out.println("\n\nТакой же граф как первый только со строками");
        Graph graph4 = new Graph();
        Vertex<String> vertex11 = new Vertex<>("one");
        Vertex<String> vertex22 = new Vertex<>("two");
        Vertex<String> vertex33 = new Vertex<>("three");
        Vertex<String> vertex44 = new Vertex<>("four");
        Vertex<String> vertex55 = new Vertex<>("five");

        System.out.println("Добавление вершин");
        graph4.addVertex(vertex11);
        graph4.addVertex(vertex22);
        graph4.addVertex(vertex33);
        graph4.addVertex(vertex55);
        graph4.addVertex(vertex11);
        graph4.addVertex(null);

        System.out.println("\nДобавление ребер");
        graph4.addEdge(vertex11, vertex22, 1);
        graph4.addEdge(vertex11, vertex33, 2);
        graph4.addEdge(vertex22, vertex33, 6);
        graph4.addEdge(vertex11, vertex44, 3);
        graph4.addEdge(vertex11, vertex11, 4);
        graph4.addEdge(vertex11, vertex22, 1);

        System.out.println("\nУдаление вершин");
        graph4.removeVertex(vertex11);
        graph4.removeVertex(vertex44);
        graph4.removeVertex(null);
        graph4.removeVertex(vertex11);

        graph4.addVertex(vertex11);
        graph4.addEdge(vertex11, vertex22, 2);
        graph4.addEdge(vertex11, vertex33, 3);

        System.out.println("\nУдаление ребер");
        graph4.removeEdge(vertex11, vertex22);
        graph4.removeEdge(vertex22, vertex44);
        graph4.removeEdge(vertex11, vertex22);
        graph4.removeEdge(vertex22, vertex33);

        graph4.addEdge(vertex11, vertex22, 2);
        graph4.addEdge(vertex22, vertex33, 3);

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent11 = graph4.getAdjacent(vertex11);
        for(int i = 0; i < adjacent11.size(); i++){
            System.out.print(adjacent11.get(i).getNumber() + " ");
        }

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent22 = graph4.getAdjacent(vertex55);

        System.out.println("\nВывод смежных вершин");
        List<Vertex<?>> adjacent33 = graph4.getAdjacent(vertex44);

        System.out.println("\nDFS");
        graph4.dfs(vertex11);
        System.out.println("\nDFS");
        graph4.dfs(vertex55);
        System.out.println("\nDFS");
        graph4.dfs(vertex44);

        System.out.println("\nBFS");
        graph4.bfs(vertex11);
        System.out.println("\nBFS");
        graph4.bfs(vertex55);
        System.out.println("\nBFS");
        graph4.bfs(vertex44);

    }
}