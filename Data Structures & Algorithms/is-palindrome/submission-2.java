class Solution {
    public boolean isPalindrome(String s) {
        char[] count = s.toLowerCase().toCharArray();
        int left = 0;
        int right = s.length()-1;
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(count[left])) left++;
            while(left < right && !Character.isLetterOrDigit(count[right])) right--;
            if(count[left] != count[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
