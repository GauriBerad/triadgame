package company;
import java.util.Scanner;
import java.util.Random;

public class triadgame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Random ran=new Random();
            while(true){
                System.out.println("let's play stone paper scissor game");
                System.out.println("Enter 0 for stone ,1 for paper and 2 for scisssor");
                int input=sc.nextInt();
                int computer=ran.nextInt(3);
                    if(input>2||input<0){
                        System.out.println("invalid input \nNo problem ,Please Try Again");
                        continue;
                    }
                    System.out.println("computer choice is "+computer);
                    if(input==computer){
                        System.out.println("It's a tie");
                    }
                    else if((input==0 && computer==1)||(input==1 && computer==2)||(input==2 && computer==0)){
                        System.out.println("computer wins");
                    }
                    else if((input==0 && computer==2)||(input==1 && computer==0)||(input==2 && computer==1)){
                        System.out.println("User wins");
                    }
                    
        sc.nextLine();                    //consume leftover newline from previous nextInt()
        System.out.println("do you want to play again? ");
        System.out.println("Enter play to continue or exit to stop playing");
        String play=sc.nextLine().toLowerCase();
            if(play.equals("exit")){
                System.out.println("Thanks for playing");
                break;
            }
            else if(play.equals("play")){
                System.out.println("let's play again");
            }
            else{
                System.out.println("invalid input");
                break;
            }
        }
        sc.close();    
    }
}