package com.angote;
import java.util.Scanner;

public class BasicCalculator {
    //find the sum
    public double findSum(double a , double b){
        return a + b;
    }

    //multiplication
    public double findProduct(double a , double b){
        return a * b;
    }

    //division

    public double findDivision(double a ,double b){
        if(b == 0){
            System.out.println("Division by zero is impossible ");
        }
        return a / b ;
    }

    public double findDifference(double a , double b){
        return a - b;
    }


    void main(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers for calculation");
        double num_one = sc.nextDouble();
        double num_two = sc.nextDouble();

        System.out.println("Enter an operator to use(+ ,- , / , *) ");
        char operator = sc.next().charAt(0);

        double result = 0;

        switch(operator){
            //add two numbers
            case '+':
                result = findSum(num_one,num_two);
                break;
            case '-':
                result = findDifference(num_one,num_two);
                break;
            case '/':
                result = findDivision(num_one,num_two);
                break;
            case '*':
                result = findProduct(num_one,num_two);
                break;
            default:
                System.out.println("Invalid operator");
        }

        System.out.println("The result: ");
        System.out.println();
        System.out.println(num_one + " "+ operator + " " + num_two + " = " + result);











    }


}
