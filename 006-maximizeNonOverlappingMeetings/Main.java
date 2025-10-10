import java.util.Arrays;

public class Main {
    public static int maximizeNonOverlappingMeetings(int[][] meetings){
        if(meetings.length == 0) return 0;
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int lastEnd = meetings[0][1];
        for(int i = 1; i < meetings.length; i++){
            int start = meetings[i][0];
            int end = meetings[1][1];
            if(start >= lastEnd){
                count ++;
                lastEnd = end;
            }
        }
        return count;
    }
}
