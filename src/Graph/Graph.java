package Graph;

import java.util.ArrayList;
import java.util.List;

public class Graph {

    private Vertex<?>[] vertices;
    private Edge[] edges;
    private int sizeVertex = 0;
    private int sizeEdge = 0;

    public Graph(){
        this.vertices = new Vertex[5];
        this.edges = new Edge[5];
    }

    public Graph(Vertex<?>[] vertices, Edge[] edges){
        this.vertices = new Vertex[vertices.length];
        for(int i = 0; i < vertices.length; i++){
            this.vertices[i] = vertices[i];
        }
        this.edges = new Edge[edges.length];
        for(int i = 0; i < edges.length; i++){
            this.edges[i] = edges[i];
        }
    }

    public void addVertex(Vertex<?> vertex){
        if(findVertex(vertex)){
            System.out.println("Вершина с таким названием уже есть в графе!");
        }
        else {
            try {
                if (sizeVertex >= vertices.length) {
                    resizeVertices(vertices.length * 2);
                }
                this.vertices[sizeVertex] = new Vertex<>(vertex.getNumber());
                sizeVertex++;
                System.out.println("Вершина " + vertex.getNumber() + " успешно добавлена");
            } catch (NullPointerException e){
                System.out.println("Ошибка при добавлении вершины");
            }
        }
    }

    public void addEdge(Vertex<?> from, Vertex<?> to, int weight){
        for(int i = 0; i < sizeEdge; i++) {
            if (from == edges[i].getFrom() && to == edges[i].getTo()) {
                System.out.println("Это ребро уже есть в графе");
                return;
            }
        }
        if(!findVertex(from) || !findVertex(to)){
            System.out.println("Нет подходящих вершин");
            return;
        }
        if(sizeEdge >= edges.length) {
            resizeEdges(edges.length * 2);
        }
        this.edges[sizeEdge] = new Edge(from, to, weight);
        sizeEdge++;
        if (from == to){
            System.out.println("Петля " + from.getNumber() + "-" + to.getNumber() + " успешно добавлена");
        }
        else {
            System.out.println("Ребро " + from.getNumber() + "-" + to.getNumber() + " успешно добавлено");
        }
    }

    public void removeVertex(Vertex<?> vertex){
        if(!findVertex(vertex)){
            System.out.println("Этой вершины нет в графе");
        }
        else {
            for (int i = 0; i < sizeEdge; i++) {
                if (vertex == edges[i].getFrom() || vertex == edges[i].getTo()) {
                    Edge tmp = edges[i];
                    edges[i] = edges[sizeEdge - 1];
                    edges[sizeEdge - 1] = tmp;
                    i--;
                    sizeEdge--;
                }
            }
            for (int i = 0; i < sizeVertex; i++) {
                if (vertex.getNumber() == vertices[i].getNumber()) {
                    Vertex<?> tmp = vertices[i];
                    vertices[i] = vertices[sizeVertex - 1];
                    vertices[sizeVertex - 1] = tmp;
                    sizeVertex--;
                    System.out.println("Вершина " + vertex.getNumber() + " успешно удалена");
                    break;
                }
            }
        }
    }

    public void removeEdge(Vertex<?> from, Vertex<?> to){
        boolean flag = false;
        for(int i = 0; i < sizeEdge; i++){
            if(from == edges[i].getFrom() && to == edges[i].getTo()){
                flag = true;
                Edge tmp = edges[i];
                edges[i] = edges[sizeEdge - 1];
                edges[sizeEdge - 1] = tmp;
                sizeEdge--;
                System.out.println("Ребро " + from.getNumber() + "-" + to.getNumber() + " успешно удалено");
                break;
            }
        }
        if (!flag){
            System.out.println("Этого ребра нет в графе");
        }
    }

    public List<Vertex<?>> getAdjacent(Vertex<?> vertex){
        List<Vertex<?>> list = new ArrayList<>();
        if(!findVertex(vertex)){
            System.out.println("Этой вершины нет в графе!");
            return list;
        }
        else{
            for(int i = 0; i < sizeEdge; i++){
                if(vertex.getNumber() == edges[i].getFrom().getNumber()){
                    list.add(edges[i].getTo());
                }
            }
        }
        if (list.isEmpty()) {
            System.out.print("Смежных вершин нет, список пуст");
        }
        return list;

    }

    public void dfs(Vertex<?> start){
        if(!findVertex(start)){
            System.out.println("Этой вершины нет в графе");
            return;
        }
        for(int i = 0; i < sizeEdge; i++){
            edges[i].getFrom().setColor((byte)0);
            edges[i].getTo().setColor((byte)0);
            edges[i].getFrom().setDistance(0);
            edges[i].getTo().setDistance(0);
        }
        dfsVisit(start);

    }

    public void dfsVisit(Vertex<?> start){

        start.setColor((byte)1);
        System.out.print(start.getNumber() + "(" + start.getDistance() + ") ");
        for(int i = 0; i < sizeEdge; i++){
            if(edges[i].getFrom() == start){
                if(edges[i].getTo().getColor() == 0){
                    edges[i].getTo().setDistance(start.getDistance() + 1);
                    dfsVisit(edges[i].getTo());
                }
            }
        }
    }

    public void bfs(Vertex<?> start){
        if(!findVertex(start)){
            System.out.println("Этой вершины нет в графе");
            return;
        }
        for(int i = 0; i < sizeEdge; i++){
            edges[i].getFrom().setColor((byte)0);
            edges[i].getTo().setColor((byte)0);
            edges[i].getFrom().setDistance(0);
            edges[i].getTo().setDistance(0);
        }
        start.setColor((byte)1);
        Queue queue = new Queue(sizeVertex + 1);
        queue.enqueue(start);
        while (!queue.isEmpty()){
            Vertex<?> vertex = queue.dequeue();
            System.out.print(vertex.getNumber() + "(" + vertex.getDistance() + ") ");
            for(int i = 0; i < sizeEdge; i++){
                if(edges[i].getFrom() == vertex && edges[i].getTo().getColor() == 0) {
                    edges[i].getTo().setColor((byte) 1);
                    edges[i].getTo().setDistance(vertex.getDistance() + 1);
                    queue.enqueue(edges[i].getTo());
                }
            }
        }
    }
    public boolean findVertex(Vertex<?> vertex){
        if(vertex == null){
            return false;
        }
        for (int i = 0; i < sizeVertex; i++) {
            if (vertices[i].getNumber() == vertex.getNumber()) {
                return true;
            }
        }
        return false;
    }

    public void resizeVertices(int newSize){
        Vertex<?>[] newVertices = new Vertex[newSize];
        for(int i = 0; i < sizeVertex; i++){
            newVertices[i] = vertices[i];
        }
        vertices = newVertices;
    }

    public void resizeEdges(int newSize){
        Edge[] newEdges = new Edge[newSize];
        for(int i = 0; i < sizeEdge; i++){
            newEdges[i] = edges[i];
        }
        edges = newEdges;
    }
}
