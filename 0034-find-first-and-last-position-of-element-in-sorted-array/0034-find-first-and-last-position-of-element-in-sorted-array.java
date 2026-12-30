class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int[] arr = new int[2];

        int l = 0, r = nums.length-1;

        int leftIdx = -1, rightIdx = -1;

        while( l <= r){

            int mid = l + (r-l)/2;

            if(nums[mid] == target){
                leftIdx=mid;

                r = mid-1;

            }else if(nums[mid] > target){
                 r = mid-1;
            }else{
                l = mid + 1;
            }
           
        }

        l = 0 ; r= nums.length-1;

        while( l <= r){

            int mid = l + (r-l)/2;

            if(nums[mid] == target){
                rightIdx=mid;

                l = mid + 1;

            }else if(nums[mid] > target){
                 r = mid-1;
            }else{
                l = mid + 1;
            }
           
        }

        return new int[]{leftIdx, rightIdx};

    }
}