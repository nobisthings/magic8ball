import java.util.Scanner;
import java.util.Random;
public class magic8ball 
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Random r=new Random();

        String[] answers={"Yes, Definitely","100%","Without a Doubt","yaass gurll!",
            "Cannot predict now","The starts say yes","Don't count on it","Very doubtful",
            "My sources say no"};

        System.out.println("Welcome to Magic 8 Ball");

        while(true)
        {
            System.out.println("Ask a Yes/No question (or type exit)");
            String question=s.nextLine();
            if (question.equalsIgnoreCase("exit"))
            {
                System.out.println("Goodbye!");
                break;
            }
            int index=r.nextInt(answers.length);
            System.out.println(answers[index]);
        }
    }

}

