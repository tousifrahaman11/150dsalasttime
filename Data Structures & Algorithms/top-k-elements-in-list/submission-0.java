class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();

        for(int num : nums){
            mp.put(num, mp.getOrDefault(num, 0)+1);
        }

        int[] res = new int[k];
        for(int i = 0; i<k; i++){
            int maxf = 0;
            int maxE = 0;

            for(int key : mp.keySet()){
                if(mp.get(key) > maxf){
                    maxf = mp.get(key);
                    maxE = key;
                }
            }    
            res[i] = maxE;
            mp.remove(maxE);
        }
        return res;
    }
}
