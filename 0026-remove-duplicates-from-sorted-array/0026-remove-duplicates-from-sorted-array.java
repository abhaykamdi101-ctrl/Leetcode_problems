class Solution {
    public int removeDuplicates(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        int low = 0;
        int high = 1;
        int k = 1;

        while(high < nums.length){
            if(nums[high] == nums[high - 1]){
                high++;
            }else{
                nums[low + 1] = nums[high];
                low++;
                k++;
                high++;
            }
        }
    return k;
    }
}