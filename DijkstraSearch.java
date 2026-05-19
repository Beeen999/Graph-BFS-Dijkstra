import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;
    private PriorityQueue<Node> pq;


    private class Node implements Comparable<Node> {
        Vertex<V> vertex;
        double distance;

        Node(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        distTo = new HashMap<>();
        pq = new PriorityQueue<>();

        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v, Double.POSITIVE_INFINITY);
        }
        distTo.put(source, 0.0);

        pq.add(new Node(source, 0.0));

        while (!pq.isEmpty()) {
            Node minNode = pq.poll();
            Vertex<V> current = minNode.vertex;


            if (minNode.distance > distTo.get(current)) continue;

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDist = distTo.get(current) + weight;

                if (newDist < distTo.get(neighbor)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    pq.add(new Node(neighbor, newDist));
                }
            }
        }
    }

    public double getDistanceTo(Vertex<V> target) {
        return distTo.getOrDefault(target, Double.POSITIVE_INFINITY);
    }
}