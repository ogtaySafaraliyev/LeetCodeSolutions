package problems4;
import java.util.*;

public class CountNumberOfBadPairs {
	public long countBadPairs(int[] nums) {
        long badPairCount = 0;
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int difference = i - nums[i];

            int currentFreq = freqMap.getOrDefault(difference, 0);

            freqMap.put(difference, currentFreq + 1);

            badPairCount += (i - currentFreq);
        }
        return badPairCount;
    }
}
