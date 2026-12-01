class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length()) {
            return false;
        }

        HashMap<Character,Integer> p = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (p.get(s.charAt(i))==null) {
                p.put(s.charAt(i),1);
            } else {
                p.put(s.charAt(i),p.get(s.charAt(i))+1);
            }
        }
        
        for (int i = 0; i < t.length(); i++) {
            if (p.get(t.charAt(i))==null || p.get(t.charAt(i))==0) {
                return false;
            } else {
                p.put(t.charAt(i),p.get(t.charAt(i))-1);
            }
        }
        return true;

    }
}
