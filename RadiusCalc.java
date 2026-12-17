import java.util.Scanner;

public class RadiusCalc {

    /**
     * @param args the command line arguments
     */
    //carry out calculations or circular items
    //such as a circle, a sphere, a cone, a column
    public static void main(String[] args) {
        
        // instantiate new Calculations object
        Calculations rad = new Calculations();
        // instantiate new Scanner object
        Scanner s = new Scanner(System.in);
        
        // welcome User to program, print calculation options
        System.out.println("This program calculates round item numbers such as \n" +
                "1 - Area of a circle (pi r^2)\n" +
                "2 - Volume of a sphere (4/3 pi r^3)\n" +
                "3 - Volume of a cone (pi r^2 h/3)\n" +
                "4 - Volume of a column (pi r^2 h)");
        System.out.println("Type the number for which one you want to calculate");
        // get User input from the console
        int i = s.nextInt();
        // series of if statements runs User-determined operation
        if (i == 1){
            rad.cCalc(s);
        }else if (i == 2){
            rad.sCalc(s);
        }else if(i == 3){
            rad.cCalc2(s);
        }else if(i == 4){
            rad.cCalc3(s);
        }
    }
}

class Calculations {
    // all methods must pass in Scanner object as a parameter
    
    // calculates the volume of a column (pi r^2 h)
    public static void cCalc3(Scanner s){
        System.out.println("enter the radius of your column, then height of your column");
        int r = s.nextInt();
        s.nextLine(); // clears out the "Enter" from the last console scan
        int h = s.nextInt();
        double result = Math.PI * Math.pow(r, 2) * h;
        System.out.println(result);
    }
    
    // calculates the volume of a cone (pi r^2 h/3)
    public static void cCalc2(Scanner s){
        System.out.println("enter the radius of your cone, then height of your cone");
        int r = s.nextInt();
        s.nextLine(); // clears out the "Enter" from the last console scan
        int h = s.nextInt();
        double result = Math.PI * Math.pow(r, 2) * (h / 3.0);
        System.out.println(result);
    }
    
    // calculates the area of a circle (pi r^2)
    public static void cCalc(Scanner s){
        System.out.println("enter the radius of your circle");
        int r = s.nextInt();
        double result = Math.PI * Math.pow(r, 2);
        System.out.println(result);
    }
    
    // calculates the volume of a sphere (4/3 pi r^3)
    public static void sCalc(Scanner s){
        System.out.println("enter the radius of your sphere");
        int r = s.nextInt();
        double result = (4.0 / 3) * Math.PI * Math.pow(r, 3);
        System.out.println(result);
    }
}