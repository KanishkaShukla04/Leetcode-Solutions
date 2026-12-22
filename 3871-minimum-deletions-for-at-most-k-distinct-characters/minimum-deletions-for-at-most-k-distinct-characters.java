class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) freq[ch - 'a']++;

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : freq)
            if (x > 0) pq.offer(x);

        int ans = 0;
        while (pq.size() > k) ans += pq.poll();

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna