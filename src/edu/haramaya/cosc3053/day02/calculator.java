package edu.haramaya.cosc3053.day02;
import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        double mark=-1.0;
        do{
            System.out.println("Enter Mark: ");
            mark=scanner.nextDouble();
            if(mark<0 ||mark>100){
                System.out.println("Invalid Mark :mark must be between 0 and 100");
            }
    }while(mark<0||mark>100);
        char letterGrade;
        if (mark>=90){letterGrade='A';}
        else if(mark>=80){letterGrade='B';}
        else if(mark>=70){letterGrade='C';}
        else if(mark>=50){letterGrade='D';}
        else {letterGrade='F';}

        String remark= switch (letterGrade) {
            case 'A' -> "Distinction";
            case 'B' -> "very good";
            case 'C' -> "good";
            case 'D' -> "satisfactory";
            case 'F' -> "fail";
            default -> "unknown Grade";



        };
        String status=(mark>=50)? "pass":"fail";
        System.out.print("\n===== GRADE REPORT =====");
        System.out.print("\nyour score: "+mark);
        System.out.println("\nLetter Grade: " + letterGrade);
        System.out.println("Pass/Fail: " + status);
        System.out.println("Remark: " + remark);

        scanner.close();


    }
}
