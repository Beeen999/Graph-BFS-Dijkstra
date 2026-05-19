public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");

        graph.addEdge(a, b, 5.0);
        graph.addEdge(a, c, 2.0);
        graph.addEdge(c, b, 1.0);
        graph.addEdge(b, d, 3.0);
        graph.addEdge(c, d, 6.0);

        System.out.println(" Дейкстры от А до D");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, a);
        if (dijkstra.hasPathTo(d)) {
            System.out.print("Путь: ");
            for (Vertex<String> v : dijkstra.pathTo(d)) {
                System.out.print(v.getData() + " ");
            }
            System.out.println("\nОбщий вес: " + dijkstra.getDistanceTo(d));
        }

        System.out.println("\nBFS от А до D ");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, a);
        if (bfs.hasPathTo(d)) {
            System.out.print("Путь по BFS: ");
            for (Vertex<String> v : bfs.pathTo(d)) {
                System.out.print(v.getData() + " ");
            }
            System.out.println();
        }
    }
}