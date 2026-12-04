import java.util.PriorityQueue;

class Solution {
    public int trapRainWater(int[][] heightMap) {
        if (heightMap == null || heightMap.length < 3 || heightMap[0].length < 3) {
            return 0; // A grid smaller than 3x3 has no interior cells to trap water
        }

        int rows = heightMap.length;
        int cols = heightMap[0].length;
        boolean[][] visited = new boolean[rows][cols];

        // Min-Heap storing {row, col, effectiveWallHeight}, sorted by height ascending
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);

        // 1. Add left and right border columns to the heap
        for (int r = 0; r < rows; r++) {
            visited[r][0] = true;
            visited[r][cols - 1] = true;
            minHeap.offer(new int[]{r, 0, heightMap[r][0]});
            minHeap.offer(new int[]{r, cols - 1, heightMap[r][cols - 1]});
        }

        // 2. Add top and bottom border rows (skipping corners already added)
        for (int c = 1; c < cols - 1; c++) {
            visited[0][c] = true;
            visited[rows - 1][c] = true;
            minHeap.offer(new int[]{0, c, heightMap[0][c]});
            minHeap.offer(new int[]{rows - 1, c, heightMap[rows - 1][c]});
        }

        int totalWater = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // 3. Shrink the boundary inward from the lowest wall
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int r = current[0];
            int c = current[1];
            int wallHeight = current[2];

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc]) {
                    visited[nr][nc] = true;

                    // If the neighbor is lower than the current boundary wall, it traps water
                    if (heightMap[nr][nc] < wallHeight) {
                        totalWater += wallHeight - heightMap[nr][nc];
                    }

                    // Push neighbor with the max height so the water level acts as the new wall
                    minHeap.offer(new int[]{nr, nc, Math.max(wallHeight, heightMap[nr][nc])});
                }
            }
        }

        return totalWater;
    }
}
