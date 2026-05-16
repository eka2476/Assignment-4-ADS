import java.util.*;

public class DijkstraSearch<V> extends Search<V> {

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> start) {
        super(graph, start);
    }

    @Override
    public List<Vertex<V>> find(Vertex<V> destination) {
        Map<Vertex<V>, Double> distances = new HashMap<>();
        Map<Vertex<V>, Vertex<V>> parentMap = new HashMap<>();
        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distances.getOrDefault(v, Double.MAX_VALUE))
        );
        Set<Vertex<V>> visited = new HashSet<>();

        // Initialize all distances to infinity
        for (Vertex<V> vertex : graph.getMap().keySet()) {
            distances.put(vertex, Double.MAX_VALUE);
        }
        distances.put(start, 0.0);
        parentMap.put(start, null);
        pq.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            if (visited.contains(current)) continue;
            visited.add(current);

            if (current.equals(destination)) {
                return buildPath(parentMap, destination);
            }

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                if (!visited.contains(neighbor)) {
                    double newDist = distances.get(current) + weight;
                    if (newDist < distances.getOrDefault(neighbor, Double.MAX_VALUE)) {
                        distances.put(neighbor, newDist);
                        parentMap.put(neighbor, current);
                        pq.add(neighbor);
                    }
                }
            }
        }

        return Collections.emptyList(); // no path found
    }

    private List<Vertex<V>> buildPath(Map<Vertex<V>, Vertex<V>> parentMap, Vertex<V> destination) {
        LinkedList<Vertex<V>> path = new LinkedList<>();
        Vertex<V> current = destination;

        while (current != null) {
            path.addFirst(current);
            current = parentMap.get(current);
        }

        return path;
    }
}
