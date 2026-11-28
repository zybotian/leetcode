package y2006;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class CanFinish {
    // {1, 0}, {2, 1}
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if (prerequisites == null || prerequisites.length == 0) {
            return true;
        }

        int[] inDegrees = new int[numCourses];
        List<List<Integer>> edges = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            edges.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            inDegrees[prerequisites[i][0]]++;
            edges.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        Queue<Integer> queue = new LinkedList<>();
        int visited = 0;
        for (int i = 0; i < inDegrees.length; i++) {
            if (inDegrees[i] == 0) {
                queue.add(i);
            }
        }

        while (!queue.isEmpty()) {
            Integer current = queue.poll();
            visited++;
            for (int neighbor : edges.get(current)) {
                inDegrees[neighbor]--;
                if (inDegrees[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }
        return numCourses == visited;
    }

    public static void main(String[] args) {
        CanFinish canFinish = new CanFinish();
        System.out.println(canFinish.canFinish(2, new int[][]{{1, 0}}));
        System.out.println(canFinish.canFinish(2, new int[][]{{1, 0}, {0, 1}}));
        System.out.println(canFinish.canFinish(3, new int[][]{{1, 0}, {2, 1}}));
        System.out.println(canFinish.canFinish(3, new int[][]{{1, 0}, {2, 1}, {0, 2}}));
    }
}
