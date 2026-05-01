import java.util.*;

class Graph {
    public record Edge(int dest, int weight) {}
    public record MtrxGraph(int size, int[][] mtrx) {}
    public record ListGraph(int size, List<List<Edge>> list) {}

    private static void addEdge(int[][] mtrx, int u, int v, int weight) { mtrx[u][v] = mtrx[v][u] = weight; }

    private static void addEdge(ListGraph graph, int u, int v, int weight) {
        graph.list().get(u).add(new Edge(v, weight));
        graph.list().get(v).add(new Edge(u, weight));
    }

    static ListGraph sparse1(){
        var graph = new ListGraph(6, new ArrayList<>());
        for(int i = 0; i < 6; i++) graph.list().add(new ArrayList<>());
        addEdge(graph, 0, 1, 4);
        addEdge(graph, 0, 2, 2);
        addEdge(graph, 1, 3, 5);
        addEdge(graph, 2, 3, 1);
        addEdge(graph, 3, 4, 3);
        addEdge(graph, 4, 5, 2);
        return graph;
    }

    static MtrxGraph dense1(){
        int[][] mtrx = new int[5][5];
        for(int[] u : mtrx) Arrays.fill(u, -1);
        addEdge(mtrx, 0, 1, 2);
        addEdge(mtrx, 0, 2, 5);
        addEdge(mtrx, 0, 3, 1);
        addEdge(mtrx, 0, 4, 4);
        addEdge(mtrx, 1, 2, 3);
        addEdge(mtrx, 1, 3, 2);
        addEdge(mtrx, 1, 4, 6);
        addEdge(mtrx, 2, 3, 3);
        addEdge(mtrx, 2, 4, 1);
        addEdge(mtrx, 3, 4, 2);
        return new MtrxGraph(5, mtrx);
    }
}