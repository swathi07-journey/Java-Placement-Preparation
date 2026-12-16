// LeetCode 3019: Number of Changing Keys
class Solution {
    public int countKeyChanges(String s) {
        int count = 0;

        for (int i = 1; i < s.length(); i++) {
            char previous = Character.toLowerCase(s.charAt(i - 1));
            char current = Character.toLowerCase(s.charAt(i));

            if (previous != current) {
                count++;
            }
        }

        return count;
    }
}
