package problems4;
import java.util.*;

public class CountNumberOfDistinctIntegersAfterReverseOperations {
	public int countDistinctIntegers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums) {
            set.add(num);
            set.add(reverse(num));
        }
        return set.size();
    }

    private int reverse(int x) {
        int reversed = 0;    

        while(x != 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;

            x /= 10;
        }
        return reversed;
    }
}
