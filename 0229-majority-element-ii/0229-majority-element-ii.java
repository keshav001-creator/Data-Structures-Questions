class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
        ArrayList<Integer> res = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();

        int freq = nums.length/3;

        for(int i = 0 ; i < nums.length ; i++){

            map.put(nums[i], map.getOrDefault(nums[i],0)+1);


        }

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){

            if(entry.getValue() > freq){
                res.add(entry.getKey());
            }
        }

        return res;
    }
}