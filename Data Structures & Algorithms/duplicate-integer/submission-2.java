class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> alreadySeen = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!alreadySeen.add(nums[i]))
                return true;
        }
        return false;
    }
}