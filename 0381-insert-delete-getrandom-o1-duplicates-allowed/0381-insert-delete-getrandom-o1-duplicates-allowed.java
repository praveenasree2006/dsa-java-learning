// Clean code
class RandomizedCollection {
    private Map<Integer, Set<Integer>> map;
    private List<Integer> list;

    public RandomizedCollection() {
        this.map = new HashMap<>();
        this.list = new ArrayList<>();
    }

    public boolean insert(int val) {
        boolean ans = map.containsKey(val);
        map.computeIfAbsent(val, key -> new HashSet<>()).add(list.size());
        list.add(val);
        return !ans;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) return false;

        int indexVal = map.get(val).iterator().next();

        map.get(val).remove(indexVal);

        if (map.get(val).isEmpty()) map.remove(val);

        if (indexVal != list.size() - 1) {

            map.get(list.get(list.size() - 1)).remove(list.size() - 1);
            map.get(list.get(list.size() - 1)).add(indexVal);

            list.set(indexVal, list.get(list.size() - 1));
        }
        list.remove(list.size() - 1);

        return true;
    }

    public int getRandom() {
        Random random = new Random();
        int ind = random.nextInt(list.size());
        return list.get(ind);
    }
}
/**
 * Your RandomizedCollection object will be instantiated and called as such:
 * RandomizedCollection obj = new RandomizedCollection();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */