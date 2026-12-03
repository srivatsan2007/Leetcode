class Solution {
    public int missingNumber(int[] n) {
        int a = n.length;
        int sum = (a * (a + 1)) / 2;
        int total = 0;
        for(int i : n){
            total += i;
        }
        return sum - total;
    }
}