import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Q1

        Scanner scanner = new Scanner(System.in);
        /*
        System.out.println("Please enter your weight in kilograms ");
        double weight = scanner.nextDouble();
        System.out.println("Please enter your height in meters ");
        double height = scanner.nextDouble();
        double BMI=weight/(height*height);
        System.out.println("Your BMI :"+ BMI );
        */

        //Q2
        /*
        System.out.println("Please enter your marks ");
        double mark = scanner.nextDouble();
        System.out.println("Please enter the total marks ");
        double totalMarks = scanner.nextDouble();
        double percentage=(mark/totalMarks)*100;
        System.out.println(percentage);
        */

        //Q3
        /*
        System.out.println("Please enter an amount in USD ");
        double amountInUSD = scanner.nextDouble();
        double exchangeRate=0.87;
        double amountInEUR=amountInUSD*exchangeRate;
        System.out.println("Amount in EUR:"+amountInEUR);
        */


        //Q4
       /* System.out.println("Please enter any word ");
        String enteredWord= scanner.nextLine();
        int wordLength=enteredWord.length();
        StringBuilder sb = new StringBuilder(enteredWord);
        StringBuilder reversed = sb.reverse();
        System.out.println("Word length :"+wordLength+" \n reversed word: "+reversed );
        */


        //Q5
        /*
        System.out.println("Please Enter your full name");
        String fullName=scanner.nextLine();
        String firstName=fullName.substring(0,fullName.indexOf(" "));
        String lastName=fullName.substring(fullName.indexOf(" "));
        System.out.println("first Name:"+firstName);
        System.out.println("last name:"+lastName);
        */

        //Q6
        /*
        System.out.println("Please Enter any sentence");
        String sentence=scanner.nextLine();
        String keyWord="Hello";
        System.out.println("is the sentence contain :"+keyWord+" ? "+sentence.contains(keyWord));
        */

        //Q7
        /*
        System.out.println("Please Enter any sentence");
        String sentence=scanner.nextLine();
        System.out.println("Enter the word to replace ");
        String wordReplace=scanner.nextLine();
        System.out.println(" Enter replacement word");
        String replacementWord=scanner.nextLine();
        String result=sentence.replace(wordReplace,replacementWord);
        System.out.println(result);
        */

        //Q8
        /*
        System.out.println("Please Enter two words");
        String word1=scanner.nextLine();
        String word2=scanner.nextLine();
        System.out.println("is the two words equals ?"+ word1.equalsIgnoreCase(word2));
        */

    }
}