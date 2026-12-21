class RandomizedCollection {
    private List<Integer> values;
    private Map<Integer, Set<Integer>> indices;
    private Random random;

    public RandomizedCollection() {
        values = new ArrayList<>();
        indices = new HashMap<>();
        random = new Random();
    }

    public boolean insert(int val) {
        boolean isNew = !indices.containsKey(val);

        indices.computeIfAbsent(val, x -> new HashSet<>())
               .add(values.size());

        values.add(val);

        return isNew;
    }

    public boolean remove(int val) {
        if (!indices.containsKey(val) ||
            indices.get(val).isEmpty()) {
            return false;
        }

        int removeIndex = indices.get(val).iterator().next();
        int lastIndex = values.size() - 1;
        int lastValue = values.get(lastIndex);

        indices.get(val).remove(removeIndex);

        if (removeIndex != lastIndex) {
            values.set(removeIndex, lastValue);

            Set<Integer> lastSet = indices.get(lastValue);
            lastSet.remove(lastIndex);
            lastSet.add(removeIndex);
        }

        values.remove(lastIndex);

        if (indices.get(val).isEmpty()) {
            indices.remove(val);
        }

        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}