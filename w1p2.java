public class w1p2 {

    void checkTypingAccuracy(String original, String typed) {
        int length = original.length();
        int matched = 0;
        int firstMismatchPosition = -1;

        for (int i = 0; i < length; i++) {
            if (original.charAt(i) == typed.charAt(i)) {
                matched++;
            } else {
                if (firstMismatchPosition == -1) {
                    firstMismatchPosition = i;
                }
            }
        }

        double accuracy = ((double) matched / length) * 100;

        System.out.printf("Matched: %d/%d | Accuracy: %.2f%%", matched, length, accuracy);

        if (firstMismatchPosition == -1) {
            System.out.println(" | No Mismatches");
        } else {
            // position is 1-based in the sample output ("position 11" for index 10)
            System.out.println(" | First Mismatch at position " + (firstMismatchPosition + 1)
                    + " ('" + original.charAt(firstMismatchPosition) + "' vs '"
                    + typed.charAt(firstMismatchPosition) + "')");
        }
    }

    public static void main(String[] args) {
        w1p2 checker = new w1p2();

        System.out.println("Test Case 1:");
        checker.checkTypingAccuracy("hello world", "hello worlt");

        System.out.println("\nTest Case 2:");
        checker.checkTypingAccuracy("coding", "coding");
    }
} 
