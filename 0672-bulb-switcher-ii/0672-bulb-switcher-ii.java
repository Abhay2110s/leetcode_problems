class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 3);
        Set<String> states = new HashSet<>();
        states.add("1".repeat(n)); 
        for (int p = 0; p < presses && p < 3; p++) {
            Set<String> next = new HashSet<>();
            for (String s : states) {
                for (int button = 1; button <= 4; button++) {
                    next.add(press(s, button));
                }
            }
            states = next;
        }
        return states.size();
    }

    private String press(String s, int button) {
        char[] c = s.toCharArray();
        for (int i = 0; i < c.length; i++) {
            int bulb = i + 1;
            boolean toggle = button == 1
                    || (button == 2 && bulb % 2 == 0)
                    || (button == 3 && bulb % 2 == 1)
                    || (button == 4 && bulb % 3 == 1);
            if (toggle) {
                c[i] = c[i] == '1' ? '0' : '1';
            }
        }
        return new String(c);
    }
}