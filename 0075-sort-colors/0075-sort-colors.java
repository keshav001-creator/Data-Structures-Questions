class Solution {
    public void sortColors(int[] nums) {

        int countZeros = 0, countOnes=0, countTwo=0;

        for(int i=0; i<nums.length ; i++){

            if(nums[i] == 0){
                countZeros ++;
            }else if(nums[i] == 1){
                countOnes++;
            }else{
                countTwo++;
            }

        }


        for(int i=0 ; i<nums.length; i++){

            if(countZeros > 0){
                nums[i] = 0;
                countZeros--;
                 
            }else if(countOnes > 0){
                nums[i] = 1;
                countOnes--;

            }else{
                nums[i] = 2;
                countTwo--;
            }

        }



        
    }
}