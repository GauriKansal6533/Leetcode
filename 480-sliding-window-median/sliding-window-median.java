class Solution {
    class Pair {
        int value, index;

        Pair(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }

    Comparator<Pair> comparator = (a, b) -> {
        int cmp = Integer.compare(a.value, b.value);
        return cmp != 0 ? cmp : Integer.compare(a.index, b.index);
    };

    TreeSet<Pair> low = new TreeSet<>(comparator);
    TreeSet<Pair> high = new TreeSet<>(comparator);

    private void add(Pair p) {
        if (low.isEmpty() || comparator.compare(p, low.last()) <= 0) {
            low.add(p);
        } else {
            high.add(p);
        }

        balance();
    }

    private void remove(Pair p) {
        if (!low.remove(p)) {
            high.remove(p);
        }

        balance();
    }

    private void balance() {
        while (low.size() > high.size() + 1) {
            high.add(low.pollLast());
        }

        while (low.size() < high.size()) {
            low.add(high.pollFirst());
        }
    }

    private double median() {
        if (low.size() > high.size()) {
            return low.last().value;
        }

        return ((double) low.last().value + high.first().value) / 2.0;
    }

    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] result = new double[n - k + 1];

        low.clear();
        high.clear();

        for (int i = 0; i < n; i++) {
            add(new Pair(nums[i], i));

            if (i >= k) {
                remove(new Pair(nums[i - k], i - k));
            }

            if (i >= k - 1) {
                result[i - k + 1] = median();
            }
        }

        return result;
    }
}