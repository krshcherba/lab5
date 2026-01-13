package ru.ablaeva.main;

import ru.ablaeva.animal.*;
import ru.ablaeva.arithmetic.*;
import ru.ablaeva.geometry.*;

import java.util.Scanner;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    task3();
                    break;
                case 4:
                    task4();
                    break;
                case 5:
                    task5();
                    break;
                case 6:
                    task6();
                    break;
                case 7:
                    task7();
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Некорректный ввод.");
                    break;
            }
        }
    }

    private static void printMenu() {
        System.out.println("Выберите задание: ");
        System.out.println("1 - Шаблоны");
        System.out.println("2 - Количество мяуканий");
        System.out.println("3 - Список");
        System.out.println("4 - Мап");
        System.out.println("5 - Сет");
        System.out.println("6 - Очередь");
        System.out.println("7 - Стрим");
        System.out.println("0 - Выход");
    }

    private static void task1() {}
    private static void task2() {}
    private static void task3() {}
    private static void task4() {}
    private static void task5() {}
    private static void task6() {}
    private static void task7() {}
}