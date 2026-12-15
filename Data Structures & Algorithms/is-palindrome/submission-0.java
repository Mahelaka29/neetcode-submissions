class Solution {
    public boolean isPalindrome(String s) {
        boolean isPalindrome = true;

        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int n = s.length();

        for(int  i = 0; i<n/2; i++){

            if(s.charAt(i) == s.charAt(n-1-i)){
                continue;
            }else{
                isPalindrome = false;
                break;
            }

        }

        if(isPalindrome){
            return true;
        }else{
            return false;
        }


    }
}
