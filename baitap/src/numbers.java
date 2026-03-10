import java.util.Scanner;

public class numbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int number = scanner.nextInt();

        if (number < 0 || number > 999) {
            System.out.println("out of ability");
        } else if (number < 10) {
            System.out.println(readOnes(number));
        } else if (number < 20) {
            int ones = number % 10;
            System.out.println(readTeens(ones));
        } else if (number < 100) {
            int tens = number / 10;
            int ones = number % 10;
            String result = readTens(tens);
            if (ones != 0) {
                result += " " + readOnes(ones);
            }
            System.out.println(result);
        } else {
            String result = getString(number);
            System.out.println(result);
        }
    }

    private static String getString(int number) {
        int hundreds = number / 100;
        int remainder = number % 100;
        String result = readOnes(hundreds) + " hundred";

        if (remainder != 0) {
            result += " and ";
            if (remainder < 10) {
                result += readOnes(remainder);
            } else if (remainder < 20) {
                result += readTeens(remainder % 10);
            } else {
                int tens = remainder / 10;
                int ones = remainder % 10;
                result += readTens(tens);
                if (ones != 0) {
                    result += " " + readOnes(ones);
                }
            }
        }
        return result;
    }

    public static String readOnes(int n) {
        return switch (n) {
            case 0 -> "zero";
            case 1 -> "one";
            case 2 -> "two";
            case 3 -> "three";
            case 4 -> "four";
            case 5 -> "five";
            case 6 -> "six";
            case 7 -> "seven";
            case 8 -> "eight";
            case 9 -> "nine";
            default -> "";
        };
    }

    public static String readTeens(int ones) {
        return switch (ones) {
            case 0 -> "ten";
            case 1 -> "eleven";
            case 2 -> "twelve";
            case 3 -> "thirteen";
            case 4 -> "fourteen";
            case 5 -> "fifteen";
            case 6 -> "sixteen";
            case 7 -> "seventeen";
            case 8 -> "eighteen";
            case 9 -> "nineteen";
            default -> "";
        };
    }

    public static String readTens(int tens) {
        return switch (tens) {
            case 2 -> "twenty";
            case 3 -> "thirty";
            case 4 -> "forty";
            case 5 -> "fifty";
            case 6 -> "sixty";
            case 7 -> "seventy";
            case 8 -> "eighty";
            case 9 -> "ninety";
            default -> "";
        };
    }
}