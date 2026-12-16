// LeetCode 520: Detect Capital
class Solution {
    public boolean detectCapitalUse(String word) {
        int uppercaseCount = 0;

        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))) {
                uppercaseCount++;
            }
        }

        boolean allUppercase = uppercaseCount == word.length();
        boolean allLowercase = uppercaseCount == 0;
        boolean firstOnlyUppercase =
                uppercaseCount == 1 && Character.isUpperCase(word.charAt(0));

        return allUppercase || allLowercase || firstOnlyUppercase;
    }
}
