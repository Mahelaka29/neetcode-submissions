class Solution {
    public boolean isAnagram(String s, String t) {

            if(s.length() != t.length()){
                return false;
            }

            HashMap<Character, Integer> SA = new HashMap<>();
            HashMap<Character, Integer> TA = new HashMap<>();

            for(int i = 0; i<s.length(); i++){
                char ch = s.charAt(i);
                if(SA.containsKey(ch)){
                    SA.put(ch, SA.get(ch) + 1);
                }else{
                    SA.put(ch, 1);
                }
            }

            for(int i = 0; i<t.length(); i++){
                char ch = t.charAt(i);
                if(TA.containsKey(ch)){
                    TA.put(ch, TA.get(ch) + 1);
                }else{
                    TA.put(ch, 1);
                }
            }

            return SA.equals(TA);
        }
}
