class Solution {
    public List<String> removeComments(String[] source) {
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean inBlock = false;

        for (String line : source) {
            int i = 0;

            while (i < line.length()) {

                if (inBlock) {
                    if (i + 1 < line.length() &&
                        line.charAt(i) == '*' &&
                        line.charAt(i + 1) == '/') {
                        inBlock = false;
                        i += 2;
                    } else {
                        i++;
                    }
                } 
                else {
                    if (i + 1 < line.length() &&
                        line.charAt(i) == '/' &&
                        line.charAt(i + 1) == '*') {
                        inBlock = true;
                        i += 2;
                    } 
                    else if (i + 1 < line.length() &&
                             line.charAt(i) == '/' &&
                             line.charAt(i + 1) == '/') {
                        break;
                    } 
                    else {
                        sb.append(line.charAt(i));
                        i++;
                    }
                }
            }

            if (!inBlock && sb.length() > 0) {
                result.add(sb.toString());
                sb.setLength(0);
            }
        }

        return result;
    }
}