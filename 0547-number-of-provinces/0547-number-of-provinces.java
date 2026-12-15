class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
         int n=isConnected.length;
        int m=isConnected[0].length;
        for(int i=0;i<n;i++){
           adj.add(new ArrayList<>());
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(isConnected[i][j]==1 && i!=j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        int cnt=0;
        int[] vis=new int[n];
        for(int i=0;i<n;i++){
            if(vis[i]==0){
              cnt++;
              bfs(i,vis,adj);
            }
        }

        return cnt;


    }

    private void bfs(int src,int[] vis,ArrayList<ArrayList<Integer>> adj){
        Queue<Integer> q=new LinkedList<>();
        q.add(src);
        vis[src]=1;
        int[] drow={-1,0,1,0};
        int[] dcol={0,1,0,-1};
        while(!q.isEmpty()){
            int node=q.poll();
            for(int it:adj.get(node)){
                if(vis[it]==0){
                    q.add(it);
                    vis[it]=1;
                }
            }
        }
    }
    
}