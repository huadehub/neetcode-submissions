class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //create a hashmap where the key is the 
        HashMap<String, List<String>> Letters = new HashMap<>();
        //loop through all the strings in the list strs
        for(int i = 0; i < strs.length; i ++){
            //for each string create a int[26] to count the letters
            int[] count = new int[26];
            for(int j = 0; j< strs[i].length(); j++){
                //creating the array
                count[strs[i].charAt(j) - 'a']++;
            }
            //putting adding the key to the hashmap
            String keys = Arrays.toString(count);
            Letters.putIfAbsent(keys, new ArrayList<>());
            Letters.get(keys).add(strs[i]);
        }
        return new ArrayList<>(Letters.values());
    }
}
