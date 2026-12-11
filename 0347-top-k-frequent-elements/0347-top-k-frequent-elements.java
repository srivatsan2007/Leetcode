class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> F = new HashMap<>();
        for(int num : nums){
            F.put(num, F.getOrDefault(num, 0) + 1);// Getting how times the number is repeated
        }
        List<Integer> list = new ArrayList<>(F.keySet());
        Collections.sort(list,(a,b) -> F.get(b) - F.get(a));// Sorting in desending order of given numbers
        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = list.get(i);
        }
        return result;
    }
}