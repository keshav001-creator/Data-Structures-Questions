class Solution {
    public List<Integer> majorityElement(int[] nums) {

        ArrayList<Integer> res = new ArrayList<>();
        boolean[] arr = new boolean[nums.length];

        int freq = nums.length / 3;
        int count = 0;
        
       for(int i = 0 ; i< nums.length ; i++){

        count = 0;

        if(arr[i]){
            continue;
        }

        for(int j = 0 ; j<nums.length; j++){

            if(nums[j] == nums[i]){
                count++;
                arr[j] = true;

            }

        }


         if(count > freq){
                res.add(nums[i]);
            
        }


       }

       

       return res;
    }
}