class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int ans = 1000;
        char res = letters[0];

        for (char ch : letters) {
            if (ch > target) {
                int diff = ch - target;

                if (diff < ans) {
                    ans = diff;
                    res = ch;
                }
            }
        }

        return res;
    }
}