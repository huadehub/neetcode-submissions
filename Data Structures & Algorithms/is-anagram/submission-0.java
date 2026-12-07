class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character, Integer> charS = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            charS.put(s.charAt(i), charS.getOrDefault(s.charAt(i), 0) + 1);
        }
        for(int i = 0; i < t.length(); i++){
            if(charS.containsKey(t.charAt(i))){
                charS.put(t.charAt(i), charS.get(t.charAt(i))-1);
                if(charS.get(t.charAt(i)) < 0){
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
        
    }
}