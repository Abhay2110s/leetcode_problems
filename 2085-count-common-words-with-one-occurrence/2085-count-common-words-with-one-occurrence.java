class Solution {
    public int countWords(String[] words1, String[] words2) {
        int count = 0 ;
        Map<String , Integer> map = new HashMap<>();
        Map<String , Integer> map2 = new HashMap<>();

        for(String w1 : words1){
            map.put(w1 , map.getOrDefault(w1,0) + 1);
        }
        for(String w : words2){
            map2.put(w , map2.getOrDefault(w,0)+1);
        }

        for(String str : words1){
            if(map.get(str) == map2.get(str) && map.get(str) == 1){
                count++;
            }
        }
        return count;
    }
}