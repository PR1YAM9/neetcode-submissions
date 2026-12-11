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
        
        List<Integer>[] buckets = new List[nums.length +1];

        for(int key : map.keySet()){
            int freq = map.get(key);
            if(buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        int count = 0;
        for(int i = buckets.length-1;i>=0 && count < k;i--){
            if(buckets[i] != null){
                for(int j : buckets[i]){
                    if(count < k){
                        ans[count] = j;
                        count++;
                    }
                }
            }
        }



        return ans;
    }
}
