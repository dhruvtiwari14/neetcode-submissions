class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length!=n-1) return false;
        // make adj list from edges given
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u); // undirected graph
        }
        boolean cycle = false;
        boolean[] visited = new boolean[n];
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {0, -1}); // node,parent
        visited[0]=true;
        int c=1;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int front = curr[0];
            int parent = curr[1];
            for(int it : adj.get(front)){
                if(visited[it]==false){
                    q.add(new int[]{it,front});
                    visited[it]=true;
                    c++;
                }
                else{
                    if(it!=parent){
                        cycle=true;
                }
            }
        }
        }
        if(c!=n) return false;
        return cycle?false:true;
    }
}
