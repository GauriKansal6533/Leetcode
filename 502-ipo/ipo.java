class Solution {
    public int findMaximizedCapital(int k, int w,
                                    int[] profits, int[] capital) {
        int n = profits.length;

        PriorityQueue<int[]> projects = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );

        PriorityQueue<Integer> available = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        for (int i = 0; i < n; i++) {
            projects.offer(new int[]{capital[i], profits[i]});
        }

        for (int i = 0; i < k; i++) {
            while (!projects.isEmpty() &&
                   projects.peek()[0] <= w) {
                available.offer(projects.poll()[1]);
            }

            if (available.isEmpty()) break;

            w += available.poll();
        }

        return w;
    }
}