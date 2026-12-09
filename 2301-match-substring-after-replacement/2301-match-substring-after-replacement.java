
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        // Step 1: Store allowed replacements
        boolean[][] map = new boolean[128][128];

        for (char[] arr : mappings) {
            map[arr[0]][arr[1]] = true;
        }

        // Step 2: Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Direct match OR allowed replacement
                if (a != b && !map[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
