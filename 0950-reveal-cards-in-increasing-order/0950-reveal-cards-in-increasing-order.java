import java.util.*;

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n = deck.length;
        int[] result = new int[n];
        Queue<Integer> q = new LinkedList<>();
        // Add all indices
        for (int i = 0; i < n; i++) {
            q.offer(i);
        }
        for (int card : deck) {
            int index = q.poll();
            result[index] = card;
            // Move next index to the back
            if (!q.isEmpty()) {
                q.offer(q.poll());
            }
        }
        return result;
    }
}