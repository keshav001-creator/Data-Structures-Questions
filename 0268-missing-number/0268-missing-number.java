class Solution {
    public int missingNumber(int[] nums) {
        
        int ans = 0;
        for(int i = 0 ; i <= nums.length; i++){

        int flag = 0;
            for(int j = 0 ; j<nums.length ; j++){

                if(i == nums[j]){
                    flag = 1;
                }
            }

            if(flag != 1){
                ans = i;
            }
        }

        return ans;

    }
}