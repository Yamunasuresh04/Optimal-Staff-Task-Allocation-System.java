import java.util.*;

class OptimalStaffTask {

    static int N = 4; // number of staff/tasks
    static int minCost = Integer.MAX_VALUE;
    static int[] bestAssignment = new int[N];

    // Function to calculate lower bound
    static int calculateBound(int[][] cost, boolean[] assigned, int level) {
        int bound = 0;
        for (int i = level; i < N; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < N; j++) {
                if (!assigned[j] && cost[i][j] < min) {
                    min = cost[i][j];
                }
            }
            bound += min;
        }
        return bound;
    }

    // Branch and Bound function
    static void branchAndBound(int[][] cost, boolean[] assigned,
                               int level, int currentCost, int[] currentAssign) {

        if (level == N) {
            if (currentCost < minCost) {
                minCost = currentCost;
                bestAssignment = currentAssign.clone();
            }
            return;
        }

        for (int j = 0; j < N; j++) {
            if (!assigned[j]) {

                assigned[j] = true;
                currentAssign[level] = j;

                int newCost = currentCost + cost[level][j];
                int bound = newCost + calculateBound(cost, assigned, level + 1);

                if (bound < minCost) {
                    branchAndBound(cost, assigned, level + 1, newCost, currentAssign);
                }

                assigned[j] = false;
            }
        }
    }

    public static void main(String[] args) {

        int[][] cost = {
                {9, 2, 7, 8},
                {6, 4, 3, 7},
                {5, 8, 1, 8},
                {7, 6, 9, 4}
        };

        boolean[] assigned = new boolean[N];
        int[] currentAssign = new int[N];

        branchAndBound(cost, assigned, 0, 0, currentAssign);

        System.out.println("Optimal Assignment:");
        for (int i = 0; i < N; i++) {
            System.out.println("Staff " + (i + 1) + " -> Task " + (bestAssignment[i] + 1));
        }

        System.out.println("Minimum Cost: " + minCost);
    }
}