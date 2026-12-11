class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> m = new HashMap<>();
        for(String s : strs){
            char ch[] = s.toCharArray(); // converting the given string to an character array
            Arrays.sort(ch); // Sorting the character to  get the different values
            String s1 = String.valueOf(ch);
            if(!m.containsKey(s1)){
                m.put(s1, new ArrayList<>());// Checking that the map contains the s1 value or not
            }
            m.get(s1).add(s);
        }
        return new ArrayList<>(m.values()); // returning the final output
    }
}