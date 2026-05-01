import java.util.*;

public class Dijkstra {
    private static int min(int[] dist, boolean[] seen){
        int min = -1;
        for (int i = 0; i < dist.length; i++) {
            if (seen[i]) continue;
            if (min == -1 || dist[i] < dist[min]) min = i;
        }
        return min;
    }

    public static int[] runArray(Graph.MtrxGraph graph, int start){
        int[] dist = new int[graph.size()];
        boolean[] seen = new boolean[graph.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        for (int count = 0; count < graph.size(); count++) {
            int curr = min(dist, seen);
            if (curr == -1 || dist[curr] == Integer.MAX_VALUE) break; //No unvisited neighbors or bridge dest rest
            seen[curr] = true;

            for (int next = 0; next < graph.size(); next++) {
                if (seen[next] || graph.mtrx()[curr][next] == -1) continue; //If seen or no edge exists

                int cost = dist[curr] + graph.mtrx()[curr][next];
                if (cost < dist[next]) dist[next] = cost;
            }
        }
        return dist;
    }

    public static int[] runHeap(Graph.ListGraph graph, int start){
        int[] dist = new int[graph.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0;

        var heap = new PriorityQueue<>(Comparator.comparingInt(Graph.Edge::weight));
        heap.add(new Graph.Edge(start, 0));

        while (!heap.isEmpty()) {
            Graph.Edge curr = heap.poll(); //Move to closest neighbor
            int cNode = curr.dest();

            if (curr.weight() > dist[cNode]) continue; //Shorter path already found

            for (Graph.Edge edge : graph.list().get(cNode)) {
                int nNode = edge.dest();
                int cost = dist[cNode] + edge.weight();

                if (cost < dist[nNode]) {
                    dist[nNode] = cost;
                    heap.add(new Graph.Edge(nNode, cost));
                }
            }
        }
        return dist;
    }
}