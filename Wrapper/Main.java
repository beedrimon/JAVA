package Wrapper;

public class Main {
    public static void main(String[] args) {
        String rawAge = "28";

        int age = Integer.parseInt(rawAge);

        System.out.println(age + 5);

        String rawPrice = "19.99";

        double price = Double.parseDouble(rawPrice);

        System.out.println(price);

        char letter = 'a';

        char letter1 = Character.toUpperCase(letter);

        System.out.println(letter1);

        Integer myScore = 100;

        String myScore1 = myScore.toString();

        System.out.println(myScore1 + 5);
    }
}
