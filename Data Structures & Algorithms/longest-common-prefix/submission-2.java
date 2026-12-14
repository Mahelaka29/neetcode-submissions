class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ref = strs[0]; //bat

        StringBuilder prefix = new StringBuilder(); //b

        for(int i=0; i<ref.length(); i++){
            boolean match = true;
            for(int j = 1; j<strs.length; j++){
               if(i >= strs[j].length() || ref.charAt(i) != strs[j].charAt(i)){
                    match = false;
                    break;
               } 
            }
            if(!match){
                break;
            }
            prefix.append(ref.charAt(i));
        }
        return prefix.toString();
    }
}