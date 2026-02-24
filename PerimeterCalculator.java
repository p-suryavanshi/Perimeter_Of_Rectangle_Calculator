import java.util.*;

public class PerimeterOfRectangle {
    static void main(String[] args) {

        //Imported Scanner class to takes input from user
        Scanner input = new Scanner(System.in);

        //Wlcoming the user by printing these massage
        System.out.println("\n-- Calculate The Perimeter Of Rectangle --\n");


        //Tkes Length of the rectangle from the user
        System.out.print("Please enter the length of your Rectangle: ");
        float length = input.nextFloat();

        //Takes Width of the rectangle from the user
        System.out.print("Please enter the width of your Rectangle: ");
        float width = input.nextFloat();

        //Delare the formula of Calculating perimeter of rectangle
        float perimeter = 2 * (length + width);

        //Printed the result of Perimeter
        System.out.println("\nThe Perimeter of your Rectangle is: " + perimeter);

    }
}
