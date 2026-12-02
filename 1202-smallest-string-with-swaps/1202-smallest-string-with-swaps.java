class Solution {
    private int[] parent;

    private int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);
    }

    private void unite(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra != rb) parent[ra] = rb;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        for (List<Integer> p : pairs) {
            unite(p.get(0), p.get(1));
        }

        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }

        char[] res = s.toCharArray();
        for (List<Integer> idxs : groups.values()) {
            int[] charCount = new int[26];
            for (int idx : idxs) {
                charCount[s.charAt(idx) - 'a']++;
            }
            Collections.sort(idxs);
            int charIdx = 0;
            for (int c = 0; c < 26; c++) {
                char ch = (char) ('a' + c);
                while (charCount[c] > 0) {
                    res[idxs.get(charIdx++)] = ch;
                    charCount[c]--;
                }
            }
        }
        return new String(res);
    }
}