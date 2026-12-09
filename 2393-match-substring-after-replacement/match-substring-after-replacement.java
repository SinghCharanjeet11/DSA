class Solution {
    public boolean matchReplacement(String s, String sub,char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] arr : mappings) {
            map.putIfAbsent(arr[0], new HashSet<>());
            map.get(arr[0]).add(arr[1]);
        }
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            for (; j < m; j++) {
                char original = sub.charAt(j);
                char target = s.charAt(i + j);
                if (original == target) {
                    continue;
                }
                if (map.containsKey(original) &&
                    map.get(original).contains(target)) {
                    continue;
                }
                break;
            }
            if (j == m) {
                return true;
            }
        }
        return false;
    }
}