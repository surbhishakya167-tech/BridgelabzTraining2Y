import java.util.Arrays;

public class GraphColoring {
    static boolean colorGraph(int[][] graph, int colors, int[] result, int vertex) {
        if (vertex == graph.length) return true;

        for (int color = 1; color <= colors; color++) {
            if (isSafe(graph, result, vertex, color)) {
                result[vertex] = color;
                if (colorGraph(graph, colors, result, vertex + 1)) return true;
                result[vertex] = 0;
            }
        }
        return false;
    }

    static boolean isSafe(int[][] graph, int[] result, int v, int color) {
        for (int i = 0; i < graph.length; i++)
            if (graph[v][i] == 1 && result[i] == color) return false;
        return true;
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0,1,1,1},
            {1,0,1,0},
            {1,1,0,1},
            {1,0,1,0}
        };
        int[] result = new int[graph.length];
        int colors = 3;
        if (colorGraph(graph, colors, result, 0))
            System.out.println(Arrays.toString(result));
        else System.out.println("No coloring possible");
    }
}
