import java.util.Scanner;
import java.util.Random;

class Main{

    public static void main(String[] args)
    {

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();

    int attempts=0;
    int guess;
    int min=1;
    int max=100;
    

    int randomnumber= random.nextInt(min,max+1);

    System.out.println("Welcome to the Number Guessing Game!");
    System.out.printf(" select Number Between %d to %d : \n",min,max);
 
        do {
            System.out.println("Enter Your guess:");
            guess=scanner.nextInt();
            attempts++;

            if(guess<randomnumber)
            {
                System.out.println("Your guess is too Low,Try Again");
            }
            else if(guess>randomnumber)
            {
                System.out.println("Your guess is  too High,Try Again");
            }
            else{
                System.out.println("You are Correct!!");
            }

        }while(guess  != randomnumber);

        System.out.println("Congratulations ! You have Won the Game");






     

    scanner.close();

    }
}