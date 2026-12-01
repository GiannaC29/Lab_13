
import java.util.Scanner;

public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString;

        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine().trim();
        } while (retString.isEmpty());

        return retString;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String retString;

        do {
            System.out.print(prompt + ": ");
            retString = pipe.nextLine().trim();
        } while (!retString.matches(regEx));

        return retString;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean valid = false;

        do {
            System.out.print(prompt + " (" + low + "-" + high + "): ");

            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine();

                if (retVal >= low && retVal <= high) {
                    valid = true;
                }
            } else {
                pipe.nextLine();
            }

        } while (!valid);

        return retVal;
    }
}
