// class Main{
//      public static void main (String[] args){
//          int age = 20;
//          String grade = "A";
//          boolean stock = true;
//          double result = 79.800;

//          System.out.println("hello");
//          System.out.println("khushi");
//          System.out.println("chouhan");
//          System.out.println(age);
//          System.out.println(grade);
//          System.out.println(stock);
//          System.out.println(result);
//      }
//     }     
   


// import java.util.Scanner;

// class Main{
//     public static void main(String[] args) {
//         Scanner tc = new Scanner(System.in);
//         // System.out.println("Enter your Course: ");
//         // String course = tc.nextLine();
//         // System.out.println("Hii my course is " + course);
//         System.out.println("Enter your first value: ");
//         int fvalue = tc.nextInt();

//         System.out.println("Enter your second value: ");
//         int lvalue = tc.nextInt();
//         System.out.println(fvalue - lvalue);
//     }
// }

// import java.util.Scanner;

// class Main{
//     public static void main(String[] args){
//         Scanner kc = new Scanner(System.in);
//         System.out.println("Enter your first number: ");
//         int fnum = kc.nextInt();
//         System.out.println("Enter your second value: ");
//         int lnum = kc.nextInt();
//         int total = fnum + lnum;
//         if (total >= 20){
//         System.out.println("valid");
//         }
//         else {
//         System.out.println("invalid");
//         }
//      }
// }

// import java.util.Scanner;

// class Main{
//     public static void main(String[] args){
//         Scanner cal = new Scanner(System.in);
//         System.out.println("Enter your name: ");
//         String fname = cal.nextLine();
//         // System.out.println("Enter your last name: ");
//         // String lname = cal.nextLine();
//         // String sum = fname   ;
//         // System.out.println(sum);
//         if (fname == "khushi"){
//             System.out.println("You are the right person");
//         }
//         else{
//             System.out.println("You are the wrong person");
//         }
//     }
// }


// import java.util.Scanner;

// class Main{
//     public static void main(String[] args){
//         Scanner work = new Scanner(System.in);
//         System.out.println("Enter value:-");
//         int value1 = work.nextInt();
//         System.out.println("Enter next value:-");
//         int value2 = work.nextInt();
//         int total = value1 * value2 ; 
//         System.out.println(total);
//     }
// }

// import java.util.Scanner ;

// class Main{
//     public static void main(String[] args){
//         Scanner calci = new Scanner(System.in);
//         System.out.println("Enter a value");
//         boolean value = calci.nextBoolean();

//         if  (value == true){
//         System.out.println("value is true");
//     }
//         else{
//             System.out.println("value is wrong");
//         }

//     }
// }

 
import java.util.Scanner ;
class Main{
    public static void main(String[] args){
        Scanner pp = new Scanner(System.in);
        System.out.println("Enter Name :");
        String name = pp.nextLine();

        System.out.println("Enter Age :");
        int age = pp.nextInt();

        System.out.println("Enter your City :");
        String city = pp.nextLine();

        System.out.println("Enter College :");
        String college = pp.nextLine();

        System.out.println("Enter Percentage :");
        double percentage = pp.nextDouble();

        System.out.println("\n--- Personal Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("College: " + college);
        System.out.println("Percentage: " + percentage);

        if (percentage >= 60) {
            System.out.println("Result: Passed with First Division");
        } else {
            System.out.println("Result: Needs Improvement");
        }
    }
}  


import java.util.Scanner ;
class Main{
    public static void main(String[] args){
        Scanner pp = new Scanner(System.in);
        System.out.println("Enter Name :");
        String name = pp.nextLine();

        System.out.println("Enter Age :");
        int age = pp.nextInt();

        System.out.println("Enter your City :");
        String city = pp.nextLine();

        System.out.println("Enter College :");
        String college = pp.nextLine();

        System.out.println("Enter Percentage :");
        double percentage = pp.nextDouble();

        System.out.println("\n--- Personal Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("City: " + city);
        System.out.println("College: " + college);
        System.out.println("Percentage: " + percentage);

        if (percentage >= 60) {
            System.out.println("Result: Passed with First Division");
        } else {
            System.out.println("Result: Needs Improvement");
        }
    }
}