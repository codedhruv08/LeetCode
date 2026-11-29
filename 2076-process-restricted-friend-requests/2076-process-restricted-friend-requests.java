class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = find(requests[i][0]);
            int rootV = find(requests[i][1]);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean canConnect = true;
            for (int[] res : restrictions) {
                int rootX = find(res[0]);
                int rootY = find(res[1]);

                // Check if merging rootU and rootV connects restricted pair (x, y)
                if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                    canConnect = false;
                    break;
                }
            }

            if (canConnect) {
                union(rootU, rootV);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int rootX, int rootY) {
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}