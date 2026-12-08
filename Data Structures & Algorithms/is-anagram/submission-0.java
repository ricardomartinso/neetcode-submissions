class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        Map<Character, Integer> sMap = new HashMap<Character, Integer>();
        Map<Character, Integer> tMap = new HashMap<Character, Integer>();

        for (char value : s.toCharArray()) {
            sMap.put(value, sMap.getOrDefault(value, 0) + 1);
        }

        for (char value : t.toCharArray()) {
            tMap.put(value, tMap.getOrDefault(value, 0) + 1);
        }

        if (sMap.equals(tMap)) return true;

        return false;
    }
}
