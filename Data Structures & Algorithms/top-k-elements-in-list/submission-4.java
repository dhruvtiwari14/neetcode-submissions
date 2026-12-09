class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        int[] ans = new int[k];
        
    Map<Integer,Integer> map = new HashMap<>();
    for(int i=0;i<n;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
    }

    PriorityQueue<Map.Entry<Integer,Integer>> pq =
    new PriorityQueue<>((a,b) ->
      Integer.compare(b.getValue(), a.getValue()));

       pq.addAll(map.entrySet());

    int z=0;
    for(int i=0;i<k;i++){
        ans[z++] = pq.poll().getKey();
    }
        return ans;
    }
}
