class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> ans  = new ArrayList<>();

        for(int num: nums){
            map.put(num , map.getOrDefault(num,0)+1);
        }

        int size = nums.length/3;

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){

            int key = entry.getKey();
            int freq = entry.getValue();

            if(freq > size){
                ans.add(key);
            }
        }

        return ans ;
    }
}