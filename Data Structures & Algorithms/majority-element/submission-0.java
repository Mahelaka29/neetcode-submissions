class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;
        int me = n / 2;

        for(int i=0; i<n; i++){

            if(!map.containsKey(nums[i])){
                map.put(nums[i], 1);
            }else{
                map.put(nums[i], map.get(nums[i])+1);
            }
            
        }

        for(int key : map.keySet()){
            if(map.get(key) > me){
                return key;
            }
        }
        return -1;
    }
}