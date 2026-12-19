class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;

        for(int i = 0; i < words.length; i++) {
            if (j + words[i].length() > s.length()) {
                return false;
            }

            String ch = s.substring(j, j + words[i].length());
            if(ch.equals(words[i])) {
                j += words[i].length();
            }
            else{
                return false;
            }
            if (j == s.length()) {
                return true;
            }
        }
        return s.length() == j;
    }
}