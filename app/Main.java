package app;

import java.util.Scanner;

import model.Filme;

public class Main {
   
    public static void main(String[] args) {

        //declaração do objeto
        Filme filme = new Filme("Marty Supreme", "drama",  150);

        Scanner sc = new Scanner(System.in);

        int op;

        sc.close();
    }

    public static int receber op(Scanner sc) {
        int op;
        try{
            op =Integer.parseInt(sc.nextLine());
        } 
    }
}
