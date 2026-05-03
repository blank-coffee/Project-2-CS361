import java.util.Arrays;
import java.util.function.Supplier;

record TestResult(Dijkstra.Result data, double timeMs, double memKb) {}

long getMem() { return Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory(); }

TestResult run(Supplier<Dijkstra.Result> f){
    System.gc();
    long startMem = getMem();
    long startTime = System.nanoTime();

    Dijkstra.Result result = null;
    for (int i = 0; i < 5; i++) result = f.get();

    double time = (System.nanoTime() - startTime) / 5_000_000.0;
    double mem = (getMem() - startMem) / 1024.0;

    return new TestResult(result, time, Math.max(0, mem));
}

void test(String graph, Graph.ListGraph list, Graph.MtrxGraph mtrx){
    var mRes = (mtrx != null)
            ? run(() -> Dijkstra.runArrMtrx(mtrx, 0))
            : run(() -> Dijkstra.runListMtrx(list, 0));

    var hRes = run(() -> Dijkstra.runHeap(list, 0));

    String type = (mtrx != null) ? "Matrix" : "List";
    System.out.printf("%-15s %-10s %10.2f ms %12.2f KB%n", graph, type, mRes.timeMs(), mRes.memKb());
    System.out.printf("%-15s %-10s %10.2f ms %12.2f KB%n", "", "Heap", hRes.timeMs(), hRes.memKb());

    if (!Arrays.equals(mRes.data().dist(), hRes.data().dist())) System.out.println("ERROR: Mismatch");
    else {
        if (!graph.matches(".*\\d{3}.*")) {
            System.out.println("Distances: " + Arrays.toString(mRes.data().dist()));
        }
        int end = mRes.data().dist().length - 1;
        System.out.printf("Final Path: %s%n", mRes.data().getPath(end));
    }
    System.out.println("-".repeat(55));
}

void main() {
    System.out.println("=".repeat(55));
    System.out.printf("%-15s %-10s %10s %15s%n", "Graph", "Method", "Time", "Mem");
    System.out.println("=".repeat(55));

    //Small tests
    test("Sparse-1", Graph.sparse1(), null);
    test("Sparse-2", Graph.sparse2(), null);
    test("Dense-1", Graph.toList(Graph.dense1()), Graph.dense1());
    test("Dense-2", Graph.toList(Graph.dense2()), Graph.dense2());
    test("Dense-3", Graph.toList(Graph.dense3()), Graph.dense3());

    //Large tests
    for (int size : new int[]{100, 500, 1000, 2000, 5000}) {
        test("Sparse-" + size, Graph.generateSparse(size), null);

        Graph.MtrxGraph dense = Graph.generateDense(size);
        test("Dense-" + size, Graph.toList(dense), dense);
    }

    Scanner sc = new Scanner(System.in);
    System.out.print("\nContinue to extreme tests (10k, 30k, 50k)? (y/n): ");
    String response = sc.nextLine().trim().toLowerCase();

    if (response.equals("y")) {
        try {
            for (int size : new int[]{10000, 30000, 50000}) {
                System.out.println("Running stress test for size: " + size);
                test("Sparse-" + size, Graph.generateSparse(size), null);

                Graph.MtrxGraph dense = Graph.generateDense(size);
                test("Dense-" + size, Graph.toList(dense), dense);
            }
        } catch (OutOfMemoryError e) { System.out.println("Error: Out of memory..."); }
    }
}