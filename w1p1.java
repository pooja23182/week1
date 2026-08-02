public class w1p1 {

    void checkDuplicateSeats(int[] seatNumbers) {
        boolean duplicateFound = false;
        int n = seatNumbers.length;

        // To avoid printing the same duplicate seat number more than once
        int[] alreadyPrinted = new int[n];
        int printCount = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    // check if this seat number has already been printed
                    boolean isPrinted = false;
                    for (int k = 0; k < printCount; k++) {
                        if (alreadyPrinted[k] == seatNumbers[i]) {
                            isPrinted = true;
                            break;
                        }
                    }

                    if (!isPrinted) {
                        System.out.println("Duplicate Seat Number Found: " + seatNumbers[i]);
                        alreadyPrinted[printCount] = seatNumbers[i];
                        printCount++;
                    }

                    duplicateFound = true;
                }
            }
        }

        if (!duplicateFound) {
            System.out.println("No Duplicate Seats Found");
        }
    }

    public static void main(String[] args) {
        w1p1 checker = new w1p1();

        int[] seats1 = {101, 102, 103, 102, 105};
        int[] seats2 = {101, 102, 103, 104, 105};

        System.out.println("Test Case 1:");
        checker.checkDuplicateSeats(seats1);

        System.out.println("\nTest Case 2:");
        checker.checkDuplicateSeats(seats2);
    }
} 
    

