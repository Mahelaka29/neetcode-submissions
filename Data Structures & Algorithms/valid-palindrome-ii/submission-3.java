class Solution {
    public boolean validPalindrome(String s) {
        boolean isP = true;

        s = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        int n = s.length();


        int left = 0;
        int right = n-1;

        while(left < right){
            if(s.charAt(left) == s.charAt(right)){
                left++;
                right--;
                continue;
            }

            int l = left + 1;
            int r = right;

            while(l < r && s.charAt(l) == s.charAt(r)){
                l++;
                r--;
            }

            if(l>=r){
                return true;
            }

            l = left;
            r = right - 1;

            while(l<r && s.charAt(l) == s.charAt(r)){
                l++;
                r--;
            }

            if(l>=r){
                return true;
            }

            return false;
        }

        return true;
    }
}