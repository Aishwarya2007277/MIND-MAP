import java.util.*;
public class MaxSubarraywithEqual0and1{
    public int maxLen(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxLen = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0)
                sum += -1;
            else
                sum += 1;
            if (sum == 0)
                maxLen = i + 1;
            if (map.containsKey(sum))
                maxLen = Math.max(maxLen, i - map.get(sum));
            else
                map.put(sum, i);
        }
    return maxLen;
    }
}