class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer>map=new HashMap<>();
         

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

       List<Integer>[] buket=new ArrayList[nums.length+1];

        for(int key:map.keySet()){
             int frq=map.get(key);

             if(buket[frq]==null){
                buket[frq]=new ArrayList<>();
             }
             buket[frq].add(key);
        }
  

       
       int[] result=new int[k];
       int index=0;

        for(int i=buket.length-1;i>=0 && index<k ;i--)
        {
                
             if(buket[i]==null) continue;

            for(int num:buket[i])
            {
                   result[index++]=num;
                   if(index==k) break;
            }
           

        }

        return result;

        
    }
}
