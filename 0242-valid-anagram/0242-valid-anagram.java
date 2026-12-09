class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
        return false;

        char x[] = s.toCharArray(); // it will convert the string to character
        char y[] = t.toCharArray();
        Arrays.sort(x);// Sorting the Array elements
        Arrays.sort(y);

        for(int i = 0; i < x.length; i++){
            if(x[i] != y[i]){
                return false;
            }
        }
        return true;
    }
}