class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Arrays.sort(nums);
        int max = 1;
        int sum = 1;
        for(int i =0;i<nums.length-1;i++){
            while(i+1 < nums.length-1 && nums[i] == nums[i+1]){
                i++;
            }
            if(nums[i+1] == nums[i]+1){
                sum+= 1;
                if(sum > max){
                    max = sum;
                }
            }
            else{
                sum = 1;
            }
        }
        return max;
    }
}
