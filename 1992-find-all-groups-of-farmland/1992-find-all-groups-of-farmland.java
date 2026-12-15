
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r = i;
                    int c = j;

                    // Find bottom-right column
                    while (c < n && land[i][c] == 1) {
                        c++;
                    }

                    // Find bottom-right row
                    while (r < m && land[r][j] == 1) {
                        r++;
                    }

                    // Store coordinates
                    result.add(new int[]{i, j, r - 1, c - 1});

                    // Mark group as visited
                    for (int x = i; x < r; x++) {
                        for (int y = j; y < c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
