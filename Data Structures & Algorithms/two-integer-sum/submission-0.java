class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] indices = new int[2];
        for(int i = 0; i< nums.length; i++){
            for(int e = i; e< nums.length; e++){
                if(i!=e && nums[i]+nums[e]==target){
                    indices[0]= i;
                    indices[1]=e;
                    break;
                }
            }
        }
        return indices;
    }
}
