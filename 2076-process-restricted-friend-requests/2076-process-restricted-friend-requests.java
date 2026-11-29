class Solution {
    int[] rank;
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        rank = new int[n];
        parent = new int[n];
        
        for(int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
        
        boolean[] ans = new boolean[requests.length];
        
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for(int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        Arrays.fill(ans, true);

        for(int i = 0; i < requests.length; i++) {
            int x = find(requests[i][0]);
            int y = find(requests[i][1]);

            boolean canAccept = true;

            if(x != y) {
                for(int[] restriction : restrictions) {
                    int a = find(restriction[0]);
                    int b = find(restriction[1]);

                    if((a == x && b == y) || (a == y && b == x)) {
                        canAccept = false;
                        break;
                    }
                }
            }
            if(canAccept) {
                ans[i] = true;
                union(x, y);
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }

    public void union(int x, int y) {
        int parent_x = find(x);
        int parent_y = find(y);

        if(parent_x == parent_y) {
            return;
        }
        else if(rank[parent_x] > rank[parent_y]) {
            parent[parent_y] = parent_x;
            // rank[parent_x]++;
        }
        else if(rank[parent_x] < rank[parent_y]) {
            parent[parent_x] = parent_y;
            // rank[parent_y]++;
        }
        else{
            parent[parent_y] = parent_x;
            rank[parent_x]++;
        }
        
    }

    public int find(int x) {
        if(parent[x] == x) return x;

        return parent[x] = find(parent[x]);
    }
}