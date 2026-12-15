
class Solution {
    public String maskPII(String s) {
        int n = s.length();

        // Email
        int at = s.indexOf('@');

        if (at != -1) {
            StringBuilder ans = new StringBuilder(n + 3);

            ans.append(Character.toLowerCase(s.charAt(0)));
            ans.append("*****");
            ans.append(Character.toLowerCase(s.charAt(at - 1)));

            for (int i = at; i < n; i++) {
                ans.append(Character.toLowerCase(s.charAt(i)));
            }

            return ans.toString();
        }

        // Phone number
        char[] digits = new char[13];
        int count = 0;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c >= '0' && c <= '9') {
                digits[count++] = c;
            }
        }

        int country = count - 10;
        StringBuilder ans = new StringBuilder(17);

        if (country > 0) {
            ans.append('+');
            for (int i = 0; i < country; i++) {
                ans.append('*');
            }
            ans.append('-');
        }

        ans.append("***-***-");
        ans.append(digits, count - 4, 4);

        return ans.toString();
    }
}
