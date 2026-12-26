/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        List<Integer> start = new ArrayList<>();
        List<Integer> end = new ArrayList<>();
        for(Interval interval : intervals) {
            start.add(interval.start);
        }
        for(Interval interval : intervals) {
            end.add(interval.end);
        }
        Collections.sort(start);
        Collections.sort(end);
        int res = 0;
        int count = 0;
        int s = 0;
        int e = 0;

        while( s < intervals.size()){
            if(start.get(s) < end.get(e)) {
                s += 1;
                count += 1;
            }else{
                e += 1;
                count -= 1;
            }
            res = Math.max(res, count);
        }
        return res;

    }
}
