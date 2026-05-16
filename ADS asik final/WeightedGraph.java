import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<Vertex<V>, List<Vertex<V>>> map;

    public WeightedGraph() {
        this.map = new HashMap<>();
    }

    public void addVertex(Vertex<V> vertex) {
        map.put(vertex, new ArrayList<>());
    }

    public void addEdge(Vertex<V> source, Vertex<V> destination, double weight) {
        // Add to adjacency map inside Vertex
        source.addAdjacentVertex(destination, weight);

        // Also track neighbors in the graph map
        map.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
        map.computeIfAbsent(destination, k -> new ArrayList<>()); // ensure destination exists
    }

    public Map<Vertex<V>, List<Vertex<V>>> getMap() {
        return map;
    }

    public List<Vertex<V>> getNeighbors(Vertex<V> vertex) {
        return map.getOrDefault(vertex, new ArrayList<>());
    }
}
