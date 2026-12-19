class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int sLen = s.length();
        int idx = 0;

        for (String word : words) {
            int wLen = word.length();
            if (idx + wLen > sLen) {
                return false;
            }

            for (int i = 0; i < wLen; i++) {
                if (s.charAt(idx + i) != word.charAt(i)) {
                    return false;
                }
            }

            idx += wLen;
            if (idx == sLen) {
                return true;
            }
        }

        return false;
    }
}