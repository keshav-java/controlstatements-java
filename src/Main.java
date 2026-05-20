import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        //if statement in java
        Scanner scanner =new Scanner(System.in);
        String name;
        boolean isStudent;
        int age;

        System.out.println("enter your name");
        name=scanner.nextLine();

        if(name.isEmpty()){
            System.out.println("you didn't enter your name😡🤬");

        }
        else{
            System.out.println("hello"+ name);
    }

        System.out.print("enter your age");
        age =scanner.nextInt();


        if (age >=65) {
        System.out.println("you are old");

    }
         else if(age>= 18){
            System.out.println("you are an adult");

        }
        else if (age <0) {
            System.out.println("you are not born yet");

        }
        else if (age ==0 ){
            System.out.println("you are a baby");
        }

        else{
            System.out.println("you are a child");
        }
        System.out.print("Are you a student: ");
        isStudent=scanner.nextBoolean();
        if(isStudent){
            System.out.println("you  are a student:");
        }
        else {
            System.out.println("you are not a student");
        }
        scanner.close();
    }
}