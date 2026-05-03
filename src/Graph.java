import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Graph {
    public record Edge(int dest, int weight) {}
    public record MtrxGraph(int size, int[][] mtrx) {}
    public record ListGraph(int size, List<List<Edge>> list) {}

    static void add(int[][] mtrx, int u, int v, int weight) { mtrx[u][v] = mtrx[v][u] = weight; }
    static void add(ListGraph graph, int u, int v, int weight){
        graph.list().get(u).add(new Edge(v, weight));
        graph.list().get(v).add(new Edge(u, weight));
    }

    static ListGraph toList(MtrxGraph mtrx){
        ListGraph graph = lGraph(mtrx.size());
        for (int i = 0; i < mtrx.size(); i++)
            for (int j = i + 1; j < mtrx.size(); j++)
                if (mtrx.mtrx()[i][j] != -1) add(graph, i, j, mtrx.mtrx()[i][j]);
        return graph;
    }

    static ListGraph lGraph(int size){
        List<List<Edge>> adjList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) adjList.add(new ArrayList<>());
        return new ListGraph(size, adjList);
    }

    static MtrxGraph mGraph(int size){
        int[][] mtrx = new int[size][size];
        for (int[] r : mtrx) Arrays.fill(r, -1);
        return new MtrxGraph(size, mtrx);
    }

    static ListGraph sparse1(){
        ListGraph graph = lGraph(6);
        int[][] edges = {{0,1,4},{0,2,2},{1,3,5},{2,3,1},{3,4,3},{4,5,2}};
        for (int[] i : edges) add(graph, i[0], i[1], i[2]);
        return graph;
    }

    static ListGraph sparse2(){
        ListGraph graph = lGraph(7);
        int[][] edges = {{0,1,3},{0,2,6},{1,3,2},{1,4,5},{2,4,4},{3,5,7},{4,6,1}};
        for (int[] i : edges) add(graph, i[0], i[1], i[2]);
        return graph;
    }

    static MtrxGraph dense1(){
        MtrxGraph graph = mGraph(5);
        int[][] edges = {{0,1,2},{0,2,5},{0,3,1},{0,4,4},{1,2,3},{1,3,2},{1,4,6},{2,3,3},{2,4,1},{3,4,2}};
        for (int[] i : edges) add(graph.mtrx(), i[0], i[1], i[2]);
        return graph;
    }

    static MtrxGraph dense2(){
        MtrxGraph graph = mGraph(6);
        int[][] edges =
                {{0,1,3},{0,2,2},{0,3,6},{0,4,5},{0,5,4},{1,2,1},{1,3,2},
                {1,4,4},{1,5,7},{2,3,3},{2,4,6},{2,5,5},{3,4,2},{3,5,4},{4,5,1}};
        for (int[] i : edges) add(graph.mtrx(), i[0], i[1], i[2]);
        return graph;
    }

    static MtrxGraph dense3(){
        MtrxGraph graph = mGraph(4);
        int[][] edges = {{0,1,1},{0,2,2},{0,3,3},{1,2,4},{1,3,5},{2,3,6}};
        for (int[] i : edges) add(graph.mtrx(), i[0], i[1], i[2]);
        return graph;
    }

    static ListGraph generateSparse(int size) {
        ListGraph graph = lGraph(size);
        java.util.Random r = new java.util.Random(42); // Seeded for reproducible results
        for (int i = 0; i < size * 2; i++) {
            int u = r.nextInt(size), v = r.nextInt(size);
            if (u != v) add(graph, u, v, r.nextInt(50) + 1);
        }
        return graph;
    }

    static MtrxGraph generateDense(int size) {
        MtrxGraph graph = mGraph(size);
        java.util.Random r = new java.util.Random(42);
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (r.nextBoolean()) add(graph.mtrx(), i, j, r.nextInt(50) + 1);
            }
        }
        return graph;
    }
}