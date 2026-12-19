class Solution {
    public int removeDuplicates(int[] nums) {
        
        if (nums.length == 0) return 0;
        
        int i = 0;
        int j = i + 1;
        int k = 1;

        int n = nums.length;

        while(j < n){
            if(nums[i]==nums[j]){
                j++;
            }else{
                i++;
                k++;
                nums[i] = nums[j];
                j++;
            }
        }

        return k;
    }
}