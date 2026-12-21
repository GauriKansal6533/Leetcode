class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.size(); i++) {
            int value = nums.get(i).get(0);
            pq.offer(new int[]{value, i, 0});
            max = Math.max(max, value);
        }

        int start = 0, end = Integer.MAX_VALUE;

        while (pq.size() == nums.size()) {
            int[] current = pq.poll();

            int min = current[0];

            if ((long) max - min < (long) end - start) {
                start = min;
                end = max;
            }

            int listIndex = current[1];
            int elementIndex = current[2] + 1;

            if (elementIndex == nums.get(listIndex).size()) {
                break;
            }

            int next = nums.get(listIndex).get(elementIndex);

            max = Math.max(max, next);

            pq.offer(new int[]{next, listIndex, elementIndex});
        }

        return new int[]{start, end};
    }
}