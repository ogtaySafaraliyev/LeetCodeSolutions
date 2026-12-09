package problems4;
import java.util.*;

public class MatchSubstringAfterReplacement {
	public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> map = new HashMap<>();
        for (char[] m : mappings)
            map.computeIfAbsent(m[0], k -> new HashSet<>()).add(m[1]);

        int n = s.length(), m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            boolean match = true;
            for (int j = 0; j < m && match; j++) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !map.getOrDefault(a, Set.of()).contains(b))
                    match = false;
            }
            if (match)
                return true;
        }
        return false;

    }
}
