package ru.vasko1300;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        int secretNumber = new Random().nextInt(10) + 1;
        System.out.println("Secret number: " + secretNumber);
        int attempts = 0;

        do {
            System.out.println("Введи число: ");
            attempts++;
        } while (!guessedMethod(secretNumber));
        System.out.println("Ура! Число " + secretNumber + " угадано!\nЗа " + (attempts) + " попыток!");
    }
    public static boolean guessedMethod(int secretNumber){
        int number = 0;
        try {
            Scanner input = new Scanner(System.in);
            number = input.nextInt();
        } catch (RuntimeException e) {
            System.out.println("Это не число! Попробуй снова.");
        }
        if (number < 1 || number > 50) {
            System.out.println("Число должно быть от 1 до 50!");
            return false;
        }
        if (number == secretNumber) {
            return true;
        } else if (number > secretNumber) {
            System.out.println("Моё число меньше.");
            return false;
        }
        System.out.println("Моё число больше.");
        return false;
    }
}
