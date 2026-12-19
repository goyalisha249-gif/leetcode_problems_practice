
class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String str = "";

        for (int i = 0; i < words.length; i++) {

            str = str + words[i];

            if (str.equals(s)) {
                return true;
            }

            // If str becomes longer than s,
            // it can never match s.
            if (str.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
