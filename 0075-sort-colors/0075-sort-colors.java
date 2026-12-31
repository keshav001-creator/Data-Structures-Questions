class Solution {
    public void sortColors(int[] nums) {

       int count_zeros = 0, count_ones = 0;

       for(int i = 0 ; i<nums.length ; i++){

        if(nums[i] == 0){
            count_zeros++;
        }

        if(nums[i] == 1){
            count_ones++;
        }

       }

       for(int i = 0 ; i < count_zeros ; i++){
        nums[i] = 0 ;
       }

       for(int i = count_zeros ;  i < count_zeros+count_ones; i++){
        nums[i] = 1 ;
       }

       for(int i =count_zeros+count_ones; i < nums.length ; i++){
        nums[i] = 2;
       }
    }
}