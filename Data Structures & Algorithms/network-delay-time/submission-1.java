class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adjacent=new ArrayList<>();
        for(int i=0;i<=n;i++){
            adjacent.add(new ArrayList<>());
        }
        for(int[] edge:times){
            adjacent.get(edge[0]).add(new int[]{edge[1],edge[2]});
        }
        PriorityQueue<int[]> minheap=new PriorityQueue<>((a,b)->a[1]-b[1]);
        minheap.offer(new int[]{k,0});
        boolean[] visited=new boolean[n+1];
        visited[0]=true;
        int visitedCount=0;
        while(minheap.size()>0){
            int[] edge=minheap.poll();
            if(visited[edge[0]]){
                continue;
            }
            // System.out.println(Arrays.toString(visited));
            // System.out.println(edge[0]);
            visited[edge[0]]=true;
            if(++visitedCount==n){
                return edge[1];
            }
            for(int[] nextEdge:adjacent.get(edge[0])){
                if(!visited[nextEdge[0]]){
                    minheap.offer(new int[]{nextEdge[0],nextEdge[1]+edge[1]});
                }
            }
        }
        return -1;
    }
}