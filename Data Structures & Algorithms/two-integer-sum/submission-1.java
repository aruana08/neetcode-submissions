class Solution {
    public int[] twoSum(int[] nums, int target) {
        // We know there is only one indice, use HashMap for O(1) checking
        HashMap<Integer, Integer> complements = new HashMap<>();
        for(int i = 0; i< nums.length; i++){
            int complement = target - nums[i];
            if(complements.containsKey(complement)){
                return new int[]{complements.get(complement), i};
            }
            complements.put(nums[i], i);
        }
        return new int[]{0, 0}; // Code never reaches this
    }
}
