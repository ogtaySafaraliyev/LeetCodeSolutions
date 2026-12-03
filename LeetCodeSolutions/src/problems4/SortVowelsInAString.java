package problems4;
import java.util.*;

public class SortVowelsInAString {
	public String sortVowels(String s) {
        PriorityQueue<Character> prQueue = new PriorityQueue<>();
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(isVowel(ch)) {
                prQueue.offer(ch);
            }
        }
        char[] chArr = s.toCharArray();
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(isVowel(ch)) {
                chArr[i] = prQueue.poll();
            }
        }
        return new String(chArr);
    }

    private boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || 
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ;
    }
}
