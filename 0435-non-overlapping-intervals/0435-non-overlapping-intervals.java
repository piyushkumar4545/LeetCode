
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {

        // Sort intervals by ending time
        Arrays.sort(intervals, (a, b) -> a[1] - b[1]);

        int count = 0;
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {

            // Overlapping interval
            if (intervals[i][0] < end) {
                count++;
            } 
            else {
                // Non-overlapping interval
                end = intervals[i][1];
            }
        }

        return count;
    }
}
