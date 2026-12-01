class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        if(n<=1) return false;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<=k;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            for(Map.Entry<Integer,Integer> e:map.entrySet()){
                if(e.getValue()>=2){
                    return true;
                }
            }
        }
            for(int i=k+1;i<n;i++){
                int left=nums[i-(k+1)];
                map.put(left,map.get(left)-1);

                if(map.get(left)==0) map.remove(left);

                map.put(nums[i],map.getOrDefault(nums[i],0)+1);

                
                if(map.get(nums[i])>=2){
                    return true;
                }
            
               
            }
        return false;
        }
    }
