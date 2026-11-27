class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        Map<Character, Integer> mp = new HashMap<>();
        for(char ch : s.toCharArray()){
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
        }

        for(char c1 : t.toCharArray()){
            if(!mp.containsKey(c1)){
                return false;
            }
            mp.put(c1, mp.get(c1)-1);
            if(mp.get(c1)<0) return false;
        }
        return true;
    }
}
