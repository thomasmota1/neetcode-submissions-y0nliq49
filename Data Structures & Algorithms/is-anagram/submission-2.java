class Solution {
    public boolean isAnagram(String s, String t) {
        if( s.length() != t.length()){
            return false;
        }
        HashMap<Character,Integer> conts = new HashMap<>();
        HashMap<Character,Integer> contt = new HashMap<>();
        for(Integer i=0; i<s.length(); i++){
            conts.put(s.charAt(i), conts.getOrDefault(s.charAt(i), 0)+1);
            contt.put(t.charAt(i), contt.getOrDefault(t.charAt(i), 0)+1);
        }
        
        return conts.equals(contt);



    }
}
