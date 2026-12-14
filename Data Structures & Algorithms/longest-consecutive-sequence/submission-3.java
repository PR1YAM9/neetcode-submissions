class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> map = new HashSet<>();
        for(int i =0;i<nums.length;i++){
            map.add(nums[i]);
        }
        int max = 0;
        for(int i =0;i<nums.length;i++){
            int curr = nums[i];
            int total = 1;
            if(map.contains(nums[i]-1)){
                continue;
            }
            else{
                while(map.contains(curr+total)){
                    total += 1;
                }
            }
            max = Math.max(total,max);
        }
        return max;
    }
}
