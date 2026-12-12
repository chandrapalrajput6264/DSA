
import java.util.*;

class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> map = new HashMap<>();

        for (String cp : cpdomains) {
            int space = cp.indexOf(' ');
            int count = Integer.parseInt(cp.substring(0, space));
            String domain = cp.substring(space + 1);

            map.put(domain, map.getOrDefault(domain, 0) + count);

            for (int i = 0; i < domain.length(); i++) {
                if (domain.charAt(i) == '.') {
                    String subdomain = domain.substring(i + 1);
                    map.put(subdomain,
                            map.getOrDefault(subdomain, 0) + count);
                }
            }
        }

        List<String> result = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            result.add(entry.getValue() + " " + entry.getKey());
        }

        return result;
    }
}
