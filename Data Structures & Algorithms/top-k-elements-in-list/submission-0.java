class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],0);
            }
            map.put(nums[i],map.get(nums[i])+1);
        }
        
        int[] ans = new int[k];
        for(int i= 0;i<k;i++){
            int max = 0;
            int maxF =0;

            for(Map.Entry<Integer,Integer> values : map.entrySet()){
                if(values.getValue() > max){
                    max = values.getValue();
                    maxF = values.getKey();
                }
            }
            ans[i] = maxF;
            map.remove(maxF);
        }
        return ans;
    }
}
