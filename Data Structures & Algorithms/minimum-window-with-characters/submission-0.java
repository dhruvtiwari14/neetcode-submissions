class Solution {
    public String minWindow(String s, String t) {
        int l1 = s.length();
        int l2 = t.length();
        int minLen = Integer.MAX_VALUE;
        int start = -1;
        int end=-1;

        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < l2; i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }

        int l = 0, r = 0;
        int cnt = 0;
        while (r < l1) {
            if (map.containsKey(s.charAt(r)) && map.get(s.charAt(r)) > 0) {
                cnt++;
            }
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) - 1);

            while (cnt == l2) { // got a substr now minimize,remove 'l'
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                    end = r;
                }
                map.put(s.charAt(l), map.getOrDefault(s.charAt(l), 0) + 1);//nikALRE TOH +1
                if(map.get(s.charAt(l)) > 0) cnt--;
                l++;
            }
            r++;
        }
        if(start==-1) return "";
        return s.substring(start,end+1);
    }
}
