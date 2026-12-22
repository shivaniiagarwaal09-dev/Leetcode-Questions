class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++)
            freq[s.charAt(i) - 'a']++;

        java.util.Arrays.sort(freq);

        int distinct = 0, ans = 0;

        for (int f : freq)
            if (f > 0)
                distinct++;

        for (int f : freq) {
            if (distinct <= k)
                break;

            if (f > 0) {
                ans += f;
                distinct--;
            }
        }

        return ans;
    }
}