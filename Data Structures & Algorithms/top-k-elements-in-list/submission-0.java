class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<>();
        int[] result = new int[k];
        for(int i = 0; i < nums.length; i ++){
            count.put(nums[i], count.getOrDefault(nums[i],0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> count.get(a) - count.get(b));
        for(int key : count.keySet()){
            pq.offer(key);
            if(pq.size() > k){
                pq.poll();
            }
        }
        for(int i = 0; i < k; i ++){
            result[i] = pq.poll();
        }
        return result;
    }
}
