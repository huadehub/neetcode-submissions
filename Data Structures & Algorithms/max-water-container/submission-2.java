class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int l = 0;
        int r = heights.length - 1;
        while(l < r){
            if(Math.min(heights[l], heights[r]) * (r-l) > max) {
                max = Math.min(heights[l], heights[r]) * (r-l);
            }
            if(heights[l] > heights[r]){
                r--;
            } else {
                l++;
            }
        }
        return max;
    }
}

//goal o(n) time o(1) space
//put height and index into a HashMap
//for each height in the hashmap, find the max can be created
//time o(n^2) space o(n)
//need to use 2 pointers, hashmap is o(n) space
//2 pointers one at start one at end, continuously calculate value of container,