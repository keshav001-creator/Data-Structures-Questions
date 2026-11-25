class Solution {
    public int removeDuplicates(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for(int j=0 ; j<nums.length; j++){

            set.add(nums[j]);
        }

        int count=set.size();

        int i = 0;

        for(int num:set){

            nums[i] = num;
            i++;
        }

        Arrays.sort(nums, 0, count);

        return count;
    }
}