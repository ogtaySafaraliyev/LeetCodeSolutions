package problems4;

public class RemoveTrailingZerosFromAString {
	public String removeTrailingZeros(String num) {
        int ending = num.length() - 1;
        
        while(ending > 0 && num.charAt(ending) == '0') {
            ending--;
        }
        return num.substring(0, ending + 1);
    }
}
