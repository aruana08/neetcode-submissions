class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        for (int i = 0; i < sArray.length; i++) {
            sMap.put(sArray[i], sMap.getOrDefault(sArray[i], 0) + 1);
            tMap.put(tArray[i], tMap.getOrDefault(tArray[i], 0) + 1);
        }

        return (sMap.equals(tMap));
    }
}
