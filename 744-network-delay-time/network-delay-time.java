class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for (int[] edge : times) {
            graph.putIfAbsent(edge[0], new ArrayList<>());
            graph.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        minHeap.offer(new int[]{k, 0});
        
        Set<Integer> visited = new HashSet<>();
        int maxTime = 0;
        
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int node = current[0];
            int time = current[1];
            
            if (visited.contains(node)) {
                continue;
            }
            
            visited.add(node);
            maxTime = time;
            
            if (visited.size() == n) {
                return maxTime;
            }
            
            if (graph.containsKey(node)) {
                for (int[] neighbor : graph.get(node)) {
                    int nextNode = neighbor[0];
                    int travelTime = neighbor[1];
                    if (!visited.contains(nextNode)) {
                        minHeap.offer(new int[]{nextNode, time + travelTime});
                    }
                }
            }
        }
        return -1;
    }
}
