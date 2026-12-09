class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
         Map<Character, Set<Character>> map = new HashMap<>();

        // Store allowed replacements
        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible window
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                // Same character or valid replacement
                if (original != target &&
                    !map.getOrDefault(original, Collections.emptySet())
                        .contains(target)) {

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