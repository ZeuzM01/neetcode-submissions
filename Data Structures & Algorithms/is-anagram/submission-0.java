class Solution {
        public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) return false;

    for (char c = 'a'; c <= 'z'; c++) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) count++;
            if (t.charAt(i) == c) count--;
        }
        if (count != 0) return false;
    }
    return true;
}
    }

