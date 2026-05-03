import java.util.*;

public class Dijkstra {

    public record Result(int[] dist, int[] root) {
        public List<Integer> getPath(int target){
            LinkedList<Integer> path = new LinkedList<>();
            if (dist[target] == Integer.MAX_VALUE) return path;
            for (int i = target; i != -1; i = root[i]) path.addFirst(i);
            return path;
        }
    }

    private record Context(int size, int[] dist, int[] root, boolean[] seen) {
        public Context(int size, int start) {
            this(size, new int[size], new int[size], new boolean[size]);
            Arrays.fill(dist, Integer.MAX_VALUE);
            Arrays.fill(root, -1);
            dist[start] = 0;
        }
        public Result toResult() { return new Result(dist, root); }
    }


    private static int min(Context ctx){
        int m = -1;
        for (int i = 0; i < ctx.size(); i++) {
            if (ctx.seen()[i]) continue;
            if (m == -1 || ctx.dist()[i] < ctx.dist()[m]) m = i;
        }
        return m;
    }

    public static Result runArrMtrx(Graph.MtrxGraph graph, int start){
        Context ctx = new Context(graph.size(), start);

        for (int i = 0; i < ctx.size(); i++) {
            int curr = min(ctx);
            if (curr == -1 || ctx.dist()[curr] == Integer.MAX_VALUE) break;

            ctx.seen()[curr] = true;
            for (int next = 0; next < ctx.size(); next++) {
                int nEdge = graph.mtrx()[curr][next];
                if (nEdge == -1 || ctx.seen()[next]) continue;

                int cost = ctx.dist()[curr] + nEdge;
                if (cost < ctx.dist()[next]) {
                    ctx.dist()[next] = cost;
                    ctx.root()[next] = curr;
                }
            }
        }
        return ctx.toResult();
    }

    public static Result runListMtrx(Graph.ListGraph graph, int start){
        Context ctx = new Context(graph.size(), start);

        for (int i = 0; i < ctx.size(); i++) {
            int curr = min(ctx);
            if (curr == -1 || ctx.dist()[curr] == Integer.MAX_VALUE) break;

            ctx.seen()[curr] = true;
            for (Graph.Edge edge : graph.list().get(curr)) {
                int next = edge.dest();
                if (ctx.seen()[next]) continue;

                int cost = ctx.dist()[curr] + edge.weight();
                if (cost < ctx.dist()[next]) {
                    ctx.dist()[next] = cost;
                    ctx.root()[next] = curr;
                }
            }
        }
        return ctx.toResult();
    }

    public static Result runHeap(Graph.ListGraph graph, int start){
        Context ctx = new Context(graph.size(), start);
        var heap = new PriorityQueue<>(Comparator.comparingInt(Graph.Edge::weight));

        heap.add(new Graph.Edge(start, 0));

        while (!heap.isEmpty()) {
            int curr = heap.poll().dest();
            if (ctx.seen()[curr]) continue;

            ctx.seen()[curr] = true;
            for (Graph.Edge nEdge : graph.list().get(curr)) {
                int next = nEdge.dest();
                if (ctx.seen()[next]) continue;

                int cost = ctx.dist()[curr] + nEdge.weight();
                if (cost < ctx.dist()[next]) {
                    ctx.dist()[next] = cost;
                    ctx.root()[next] = curr;
                    heap.add(new Graph.Edge(next, cost));
                }
            }
        }
        return ctx.toResult();
    }
}