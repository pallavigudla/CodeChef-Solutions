class Solution {
    int i = 0;
    public String decodeString(String s) {
        StringBuilder result = new StringBuilder();
        while (i < s.length() && s.charAt(i) != ']') {
            if (Character.isDigit(s.charAt(i))) {
                int count = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    count = count * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i++;
                String decoded = decodeString(s);
                i++;
                while (count-- > 0) {
                    result.append(decoded);
                }
            } else {
                result.append(s.charAt(i++));
            }
        }
        return result.toString();
    }
}