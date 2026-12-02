class Solution {
    int[] parent;
    int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> p : pairs) {
            union(p.get(0), p.get(1));
        }

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);

        }
        char[] res = s.toCharArray();

        for (List<Integer> p : map.values()) {
            int[] charCount = new int[26];
            for (int idx : p) {
                charCount[s.charAt(idx) - 'a']++;
            }
            Collections.sort(p);

            int charIdx = 0;
            for (int c = 0; c < 26; c++) {
                char ch = (char) ('a' + c);
                while (charCount[c] > 0) {
                    res[p.get(charIdx++)] = ch;
                    charCount[c]--;
                }
            }

        }

        return new String(res);

    }

    public int find(int x) {
        if (parent[x] == x)
            return x;

        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y) {
        int par_x = find(x);
        int par_y = find(y);

        if (par_x == par_y)
            return;

        if (rank[par_x] < rank[par_y]) {
            parent[par_x] = par_y;
        } else if (rank[par_x] > rank[par_y]) {
            parent[par_y] = par_x;
        } else {
            parent[par_x] = par_y;
            rank[par_y]++;
        }
    }

}