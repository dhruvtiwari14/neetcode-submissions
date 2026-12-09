class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        int[] ans = new int[k];
        
    Map<Integer,Integer> map = new HashMap<>();
    for(int i=0;i<n;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
    }

    PriorityQueue<Integer> pq =//made a pq which stores map<val,freq> in descending
    new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));

    for(int key : map.keySet()){
       pq.add(key);

    if(pq.size()>k) pq.poll();//only k size pq onnce size exceeed we pop soat last all min will be popped and max will be left in pq
    }

    int z=0;
    for(int i=0;i<k;i++){
        ans[z++] = pq.poll();
    }
        return ans;
    }
}
