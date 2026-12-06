
class Solution {
    public int strStr(String haystack, String needle) {

        int n = haystack.length();
        int m = needle.length();

        // Check every possible starting position
        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            // Compare characters of both strings
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            // If all characters match
            if (j == m) {
                return i;
            }
        }

        // Needle not found
        return -1;
    }
}
