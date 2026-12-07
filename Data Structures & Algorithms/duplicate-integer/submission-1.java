class Solution {
    public boolean hasDuplicate(int[] nums) {
        /*HashMap<Integer, Integer> count = new HashMap<>();
        for(int i: nums){
            count.put(i, count.getOrDefault(i, 0) + 1);
        }
        for(int s: count.keySet()){
            if(count.get(s) != 1){
                return true;
            }
        }
        return false;
        */
        HashSet<Integer> seen = new HashSet<>();
        for(int i: nums){
            if(!seen.add(i)){
                return true;
            }
        }
        return false;
    }
}