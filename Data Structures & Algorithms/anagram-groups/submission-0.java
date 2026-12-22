class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> letterInventory = new HashMap<>();
        List<List<String>> anagrams = new ArrayList<List<String>>();
        for(int i = 0; i<strs.length; i++){
            int[] freqTable = new int[26];
            for(int c = 0 ; c < strs[i].length(); c++){
                freqTable[strs[i].charAt(c) - 'a']++;
            }
            String key = Arrays.toString(freqTable);
            if(letterInventory.containsKey(key)){
                letterInventory.get(key).add(strs[i]);
            } else{
                List<String> list = new ArrayList<>();
                list.add(strs[i]);
                letterInventory.put(key, list);
            }
        }

        for(String key : letterInventory.keySet()){
            anagrams.add(letterInventory.get(key));
        }
        return anagrams;
    }
}
