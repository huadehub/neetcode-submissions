class Solution {
    public int trap(int[] height) {
        /*HashMap<Integer,Integer> counts = new HashMap<>();
        for(int i = 0; i < height.length; i ++){
            count.put(height[i], i);
        }
        for(int count: counts.keySet()){
            if()
        }
        */
        int l = 0;
        int r = height.length - 1;
        int size = 0;
        int leftMax = 0;
        int rightMax = 0;
        while(r > l){ 
            /* 
            while(height[l + 1] > height[l]){
                l++;
            }
            while(height[r-1] > height[r]){
                r--;
            }
            */
            if(height[l] < height[r]){
                leftMax = Math.max(leftMax, height[l]); 
                size += leftMax - height[l];
                l++;
            } else {
                rightMax = Math.max(rightMax, height[r]);
                size += rightMax - height[r];
                r--;
            }
        }
        return size;
    }
}
//goal o(n) time and space
