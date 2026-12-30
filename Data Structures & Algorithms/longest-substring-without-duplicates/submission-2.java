class Solution {
    public int lengthOfLongestSubstring(String s) {
        /* int maxLen = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            char c = s.charAt(right);
            if(s.substring(left, right).contains(String.valueOf(c))){
                left = s.indexOf(c, left) + 1;
            }
            maxLen = Math.max(right - left + 1, maxLen);
        }
        return maxLen;
        */
        HashSet<Character> seen = new HashSet<>();
        int maxLen = 0;
        int left = 0;
        for(int right = 0; right < s.length(); right++){
            while (seen.contains(s.charAt(right))){
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(right));
            maxLen = Math.max(right - left + 1, maxLen);
        }
        return maxLen;
    }
}
