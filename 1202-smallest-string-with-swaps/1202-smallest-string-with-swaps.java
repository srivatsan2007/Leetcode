
class Solution {
    int[] p;

    int find(int x) {
        if (p[x] != x) p[x] = find(p[x]);
        return p[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];

        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> pair : pairs) {
            p[find(pair.get(0))] = find(pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(find(i), k -> new PriorityQueue<>())
               .add(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            ans.append(map.get(find(i)).poll());
        }

        return ans.toString();
    }
}
