class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int INF = m + 1;

        // pre[i]: chars of t consumed to greedily match s[0..i-1]; INF if impossible
        int[] pre = new int[n + 1];
        pre[0] = 0;
        for (int i = 0; i < n; i++) {
            if (pre[i] == INF) {
                pre[i + 1] = INF;
                continue;
            }
            int j = pre[i];
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            pre[i + 1] = (j == m) ? INF : j + 1;
        }

        // suf[i]: largest start index in t so that s[i..n-1] is a subsequence of t[suf[i]..]; -1 if impossible
        int[] suf = new int[n + 1];
        suf[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] == -1) {
                suf[i] = -1;
                continue;
            }
            int j = suf[i + 1] - 1;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j; // -1 if not found
        }

        // Try replacing each index i (the replaced char can match any free position in t)
        for (int i = 0; i < n; i++) {
            if (pre[i] != INF && suf[i + 1] != -1 && pre[i] < suf[i + 1]) {
                return true;
            }
        }
        return false;
    }
}