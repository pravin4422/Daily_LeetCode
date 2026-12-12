import java.util.*;

class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {

        boolean[][] graph = new boolean[numCourses][numCourses];

        // Build prerequisite graph
        for (int[] p : prerequisites) {
            graph[p[0]][p[1]] = true;
        }

        // Floyd-Warshall algorithm
        for (int k = 0; k < numCourses; k++) {
            for (int i = 0; i < numCourses; i++) {
                for (int j = 0; j < numCourses; j++) {

                    if (graph[i][k] && graph[k][j]) {
                        graph[i][j] = true;
                    }
                }
            }
        }

        // Answer queries
        List<Boolean> result = new ArrayList<>();

        for (int[] query : queries) {
            result.add(graph[query[0]][query[1]]);
        }

        return result;
    }
}