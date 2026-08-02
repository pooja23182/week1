public class w1p3 {

    void findLongestStreak(String signalLog) {
        int currentStreak = 1;
        char currentChar = signalLog.charAt(0);

        int maxStreak = 1;
        char maxChar = signalLog.charAt(0);

        for (int i = 1; i < signalLog.length(); i++) {
            if (signalLog.charAt(i) == currentChar) {
                currentStreak++;
            } else {
                currentChar = signalLog.charAt(i);
                currentStreak = 1;
            }

            if (currentStreak > maxStreak) {
                maxStreak = currentStreak;
                maxChar = currentChar;
            }
        }

        System.out.println("Longest Streak: '" + maxChar + "' repeated " + maxStreak + " times");
    }

    public static void main(String[] args) {
        w1p3 analyzer = new w1p3();

        System.out.println("Test Case 1:");
        analyzer.findLongestStreak("RRGGGYRR");

        System.out.println("\nTest Case 2:");
        analyzer.findLongestStreak("RRRRYYGG");
    }
}
