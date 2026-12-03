class Solution {
    public void moveZeroes(int[] n) {
        int start = 0;
        for(int i = 0; i < n.length; i++){
            if(n[i] != 0){
                n[start] = n[i];
                start++;
            }
        }
        for(int i = start; i < n.length; i++)
            n[i] = 0;
        
    }
}