 public class w1p5 {

    void classifyWordLengths(String review) {
        String[] words = review.trim().split("\\s+");

        int shortCount = 0, mediumCount = 0, longCount = 0;

        for (int i = 0; i < words.length; i++) {
            // strip punctuation so it doesn't affect the letter count
            String word = words[i].replaceAll("[^a-zA-Z]", "");
            int len = word.length();

            if (len == 0) {
                continue; // skip empty tokens (e.g., stray punctuation)
            } else if (len <= 4) {
                shortCount++;
            } else if (len <= 8) {
                mediumCount++;
            } else {
                longCount++;
            }
        }

        System.out.println("Short: " + shortCount + " | Medium: " + mediumCount + " | Long: " + longCount);
    }

    public static void main(String[] args) {
        w1p5 profiler = new w1p5();

        profiler.classifyWordLengths("This movie was absolutely fantastic and thrilling");
    }
} 
