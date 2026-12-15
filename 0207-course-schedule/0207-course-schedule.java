class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
       ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
       int n=numCourses;
       for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
       }

       for(int[] edge:prerequisites){
        int u=edge[0];
        int v=edge[1];
        adj.get(v).add(u);
       }

       int[] inc=new int[n];
       for(int i=0;i<n;i++){
        for(int it:adj.get(i)){
            inc[it]+=1;
        }
       }

       Queue<Integer> q=new LinkedList<>();
       for(int i=0;i<n;i++){
           if(inc[i]==0){
            q.add(i);
           }
       }
       int cnt=0;
       while(!q.isEmpty()){
        int node=q.poll();
        cnt++;
        for(int it:adj.get(node)){
            inc[it]--;
            if(inc[it]==0){
                q.add(it);
            }
        }
       }

       return cnt==n;
        
    }
}