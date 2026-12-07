class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        HashSet<Integer> count = new HashSet<>();
        for(int num : nums){
            count.add(num);
        }
        for(int num: count){
            if(!count.contains(num-1)){
                int len = 1;
                while(true){
                    if(count.contains(num + len)){
                        len++;
                    } else {
                        break;
                    }   
                }
                longest = Math.max(len, longest);
            }
            
        }
        return longest;
    }
}
