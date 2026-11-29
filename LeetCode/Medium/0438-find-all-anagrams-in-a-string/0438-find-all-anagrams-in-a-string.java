
class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int m = s.length();
        int n = p.length();

        if (m < n) return ans;

        int[] freq = new int[26];

        // Frequency of characters required from p
        for (int i = 0; i < n; i++) {
            freq[p.charAt(i) - 'a']++;
        }

        int left = 0;
        int needed = n;

        for (int right = 0; right < m; right++) {

            // Add current character
            char ch = s.charAt(right);

            if (freq[ch - 'a'] > 0) {
                needed--;
            }

            freq[ch - 'a']--;

            // Maintain fixed window size
            if (right - left + 1 > n) {

                char removed = s.charAt(left);

                freq[removed - 'a']++;

                if (freq[removed - 'a'] > 0) {
                    needed++;
                }

                left++;
            }

            // Full window and all required characters matched
            if (right - left + 1 == n && needed == 0) {
                ans.add(left);
            }
        }

        return ans;
    }
}
