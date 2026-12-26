class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer> set = new HashSet<>();

        for (int num : bulbs) {
            if (set.contains(num)) {
                set.remove(num);
            } else {
                set.add(num);
            }
        }

        List<Integer> lst = new ArrayList<>(set);

        Collections.sort(lst);

        return lst;
    }
}