class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> solution = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < nums.length-2; i++){
            int target = nums[i] * -1;
            int l = i + 1;
            int r = nums.length - 1;
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }

            while (l < r){
                int sum = nums[l] + nums[r];
                if(sum > target){ 
                    r--;
                } else if (sum < target){ 
                    l++; 
                } else { 
                    solution.add(new ArrayList<Integer>(List.of(nums[i], nums[l], nums[r])));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                    while (l < r && nums[r] == nums[r + 1]) {
                        r--;
                    }
                }
            }
        }
        return solution;
    }
}

//manual way, create an hashmap with int and count, for each int, find a 2 sum that is equal to the negative value of the int, if doesnt exist move on to the next number
//time complexity: o(n^2 + n) space complexity: o(n)
//goal o(n^2) and o(1) space