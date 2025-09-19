import java.util.Scanner;
public class FootballPlayers {
    public static void main(String[] args) {
        Scanner footballInfo = new Scanner(System.in);

        System.out.println("Enter Your Name, Age, Height, Weight and Jersey Number");

        String name;
        int age;
        float height;
        float weight;
        int jersey_number;

        name = footballInfo.nextLine();
        age = footballInfo.nextInt();
        height = footballInfo.nextFloat();
        weight = footballInfo.nextFloat();
        jersey_number = footballInfo.nextInt();

        System.out.println("Player Name - "+name);
        System.out.println("Age - "+age);
        System.out.println("Height - "+height+"m");
        System.out.println("Weight - "+weight+"lbs");
        System.out.println("Jersey Number - "+jersey_number);

        //Task 2

        float pound = 0.45359237f;
        int meter = 100;

        float weight_inKilos = weight * pound;
        float height_inCentimeters = height * meter;

    }
}

