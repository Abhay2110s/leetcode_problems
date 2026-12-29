class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int a;
        if(ruleKey.equals("type")){
            a = 0;
        }
        else if(ruleKey.equals("color")){
            a=1;
        }
        else{
            a=2;
        }

        int c = 0;
        for (List<String> item : items) {
            if (item.get(a).equals(ruleValue)) {
                c++;
            }
        }

        return c;
    }
}