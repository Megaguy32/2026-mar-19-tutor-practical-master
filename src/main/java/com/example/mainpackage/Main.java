package com.example.mainpackage;


public class Main {
    public static void printAnswer(MathsProblem theAnswer) {
        System.out.println(theAnswer.answer);
    }

    public static void main(String[] args) {
        Minus instanceA = new Minus(5);
        Minus instanceB = new Minus(3);

        Divide instanceC = new Divide(12);
        Divide instanceD = new Divide(6);

        // TODO call the methods of the instances so that
        //   each instance respectively has a .minus or a .divide method that you can call
        // 1) A's answer becomes A - B

        // 2) B's answer becomes B - A

        // 3) C's answer becomes C / D

        // 4) D's answer becomes D / C


        // TODO uncomment the 4 following lines and fill in the blanks, use polymorphism
        //   you'll see that a child can be recognised as it's parent
        //MathsProblem answerA = ;
        //MathsProblem answerB = ;
        //MathsProblem answerC = ;
        //MathsProblem answerD = ;

        System.out.println("Answer A is: ");
        printAnswer(answerA);
        System.out.println("Answer B is: ");
        printAnswer(answerB);
        System.out.println("Answer C is: ");
        printAnswer(answerC);
        System.out.println("Answer D is: ");
        printAnswer(answerD);
    }








}
