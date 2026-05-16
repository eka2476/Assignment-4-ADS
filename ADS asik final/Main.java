import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Create vertices
        Vertex<String> almaty    = new Vertex<>("Almaty");
        Vertex<String> astana    = new Vertex<>("Astana");
        Vertex<String> shymkent  = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe    = new Vertex<>("Aktobe");

        // Create weighted graph
        WeightedGraph<String> graph = new WeightedGraph<>();
        graph.addVertex(almaty);
        graph.addVertex(astana);
        graph.addVertex(shymkent);
        graph.addVertex(karaganda);
        graph.addVertex(aktobe);

        // Add edges (directed, with weights)
        graph.addEdge(almaty,    astana,    1200.0);
        graph.addEdge(almaty,    shymkent,   700.0);
        graph.addEdge(shymkent,  astana,     800.0);
        graph.addEdge(astana,    karaganda,  200.0);
        graph.addEdge(karaganda, aktobe,     900.0);
        graph.addEdge(almaty,    aktobe,    2000.0);

        System.out.println("=== BFS: Almaty -> Aktobe ===");
        Search<String> bfs = new BreadthFirstSearch<>(graph, almaty);
        List<Vertex<String>> bfsPath = bfs.find(aktobe);
        printPath(bfsPath);

        System.out.println("\n=== Dijkstra: Almaty -> Aktobe ===");
        Search<String> dijkstra = new DijkstraSearch<>(graph, almaty);
        List<Vertex<String>> dijkstraPath = dijkstra.find(aktobe);
        printPath(dijkstraPath);

        System.out.println("\n=== BFS: Almaty -> Karaganda ===");
        Search<String> bfs2 = new BreadthFirstSearch<>(graph, almaty);
        printPath(bfs2.find(karaganda));

        System.out.println("\n=== Dijkstra: Almaty -> Karaganda ===");
        Search<String> dijkstra2 = new DijkstraSearch<>(graph, almaty);
        printPath(dijkstra2.find(karaganda));
    }

    private static <V> void printPath(List<Vertex<V>> path) {
        if (path.isEmpty()) {
            System.out.println("No path found.");
            return;
        }
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }
}
