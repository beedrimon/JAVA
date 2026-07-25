import java.util.Scanner;

public class QuizGame{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {"What is the only language a computer directly understands?",
                                "Which programming language is named after an Indonesian coffee and a famous island?",
                                "What do you call a named memory location used to store data in a program?",
                                "Which popular programming language is widely used for artificial intelligence and web development, and named after a famous British comedy group?",
                                "What specific character is commonly used to terminate a line of code in languages like C, C++, and Java?"};

        String[][] options = {{"A. Binary","B. Python", "C. English", "D. Assembly"},
                                {"A. Latte", "B. Mocha", "C. Java", "D. Espresso"},
                                {"A. Function", "B. Variable", "C. Class", "D. Constant"},
                                {"A. Python", "B. Anaconda", "C. Viper", "D. Monty"},
                                {"A. Comma","B. Period", "C. Colon","D. Semicolon"}};

        char[] answers = {'a','c','b','a','d'};
        int score = 0;
        char guess;

        System.out.println("*************************");
        System.out.println("Welcome to the Java Game!");
        System.out.println("*************************");

        System.out.println("Answer the following questions: ");

        for(int i = 0 ; i < questions.length ; i++ ){
            System.out.println(questions[i]);

            for(String option : options[i]){
                System.out.println(option);
            }
            System.out.println("");

            System.out.print("Enter your answers: ");
            guess = scanner.next().toLowerCase().charAt(0);
            if(guess == answers[i]){
                System.out.println("****************");
                System.out.println("You are Correct!");
                System.out.println("****************");
                score++;
            }
            else{
                System.out.println("****************");
                System.out.println("You are Wrong!");
                System.out.println("****************");
            }
        }

        System.out.println("You got a score of " + score + " out of " + questions.length);
        scanner.close();



    }
}