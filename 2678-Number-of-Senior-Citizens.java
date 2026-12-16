// LeetCode 2678: Number of Senior Citizens
class Solution {
    public int countSeniors(String[] details) {
        int count = 0;

        for (String passenger : details) {
            // Age is stored at indexes 11 and 12 (end index 13 is excluded).
            int age = Integer.parseInt(passenger.substring(11, 13));

            if (age > 60) {
                count++;
            }
        }

        return count;
    }
}
