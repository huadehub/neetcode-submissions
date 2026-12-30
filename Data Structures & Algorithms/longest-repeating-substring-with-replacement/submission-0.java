class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int left = 0;
        int bestChar = 0;
        HashMap<Character, Integer> seen = new HashMap<>();
        for(int right = 0; right < s.length(); right ++){
            char r = s.charAt(right);
            seen.put(r, seen.getOrDefault(r, 0) + 1);
            bestChar = Math.max(bestChar, seen.get(r));
            while(bestChar + k < right - left + 1){
                char l = s.charAt(left);
                seen.put(l, seen.getOrDefault(l,0) - 1);
                left++;
            }
        
            maxLen = Math.max(right - left + 1, maxLen);
        }
        return maxLen;
    }
}

//store a hashmap of character Integer
//have a substring of right - left,
//update the hashmap when moving the window