class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer, Integer> r = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            int diff = target - nums[i];

            if(r.containsKey(diff)){
                return new int[]{r.get(diff), i};
            }else{
                r.put(nums[i], i);
            }

            
        }

        return new int[]{};
    }
}
