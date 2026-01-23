package ru.ablaeva.main;

import ru.ablaeva.animal.*;
import ru.ablaeva.arithmetic.*;
import ru.ablaeva.geometry.*;
import ru.ablaeva.people.*;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;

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

    private static void task1() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Введите числитель: ");
        int numerator = scanner.nextInt();
        
        System.out.print("Введите знаменатель: ");
        int denominator = scanner.nextInt();
        
        try {
            Fraction regular = new Fraction(numerator, denominator);
            CachedFraction cached = new CachedFraction(numerator, denominator);
            
            System.out.println("\nОбычная дробь: " + regular);
            System.out.println("Кэширующая дробь: " + cached);
            
            System.out.println("\nТест производительности:");
            
            long start = System.nanoTime();
            for (int i = 0; i < 1000000; i++) {
                regular.getValue();
            }
            long regularTime = System.nanoTime() - start;
            
            start = System.nanoTime();
            for (int i = 0; i < 1000000; i++) {
                cached.getValue();
            }
            long cachedTime = System.nanoTime() - start;
            
            System.out.printf("Обычная: " + regularTime / 1_000_000.0);
            System.out.printf("\nКэширующая: " + cachedTime / 1_000_000.0);
            System.out.printf("\nУскорение: " + (double)regularTime / cachedTime);
            
            System.out.print("\nВведите новый числитель: ");
            int newNumerator = scanner.nextInt();
            
            cached.setNumerator(newNumerator);
            System.out.println("После изменения числителя:");
            System.out.println("Кэш валиден: " + cached.isCacheValid());
            System.out.println("Новое значение: " + cached.getValue());
            System.out.println("Кэш валиден теперь: " + cached.isCacheValid());
        
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    
    private static void task2() {
        Cat cat = new Cat("Барсик");
        final int[] counter = {0};
        
        Meowable countingCat = new Meowable() {
            @Override
            public void meow() {
                cat.meow();
                counter[0]++;
            }
        };
        
        Meowable[] meowables = new Meowable[3];
        Arrays.fill(meowables, countingCat);
        
        System.out.println("До: " + counter[0]);
        MeowService.makeAllMeow(meowables);
        System.out.println("После: " + counter[0]);
    }

    private static void task3() {
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 10));
        
        System.out.println("До слияния:");
        System.out.println("list1 = " + list1);
        System.out.println("list2 = " + list2);
        
        ListMerger.mergeInto(list1, list2);
        
        System.out.println("После слияния:");
        System.out.println("list1 = " + list1);
        System.out.println("list2 = " + list2);
        System.out.println();
    }

    private static void task4() {
        System.out.println("=== Задание 4: Школьное многоборье ===");
        
        System.out.print("Введите количество участников: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        
        if (n <= 0 || n > 100) return;
        
        Map<Integer, List<String>> results = new TreeMap<>(Collections.reverseOrder());
        
        for (int i = 0; i < n; i++) {
            System.out.print("Участник " + (i + 1) + ": ");
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            
            if (parts.length < 6) {
                i--; continue;
            }
            
            if (parts[0].length() > 20 || parts[1].length() > 15) {
                System.out.println("Ошибка длины имени/фамилии!");
                i--; continue;
            }
            
            int total = 0;
            StringBuilder sb = new StringBuilder();
            
            for (int j = 0; j < 4; j++) {
                int score = Integer.parseInt(parts[2 + j]);
                score = Math.max(0, Math.min(10, score));
                total += score;
                sb.append(score).append(" ");
            }
            
            String info = parts[0] + " " + parts[1] + " [" + sb.toString().trim() + "]";
            results.computeIfAbsent(total, k -> new ArrayList<>()).add(info);
        }
        
        System.out.println("\nЛучшие участники:");
        
        int count = 0;
        Integer lastScore = null;
        
        for (Map.Entry<Integer, List<String>> entry : results.entrySet()) {
            if (count >= 3 && !entry.getKey().equals(lastScore)) {
                break;
            }
            
            lastScore = entry.getKey();
            
            for (String participant : entry.getValue()) {
                System.out.println(participant + " - " + entry.getKey() + " баллов");
                count++;
            }
        }
        
        System.out.println("\nВсего показано: " + count + " участников");
    }

    private static void task5() {
        System.out.print("Введите путь к файлу: ");
        String filePath = scanner.nextLine();

        try {
            Scanner fileScanner = new Scanner(new File(filePath), "UTF-8");
            HashSet<Character> letters = new HashSet<>();

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().toLowerCase(); // приводим к нижнему регистру
                for (char c : line.toCharArray()) {
                    if ((c >= 'а' && c <= 'я') || c == 'ё') { // проверка на русскую букву
                        letters.add(c);
                    }
                }
            }

            fileScanner.close();
            System.out.println(letters.size());
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден! Проверьте путь: " + filePath);
        }
    }
    private static void task6() {
        List<Integer> numbers = Arrays.asList(1, 2, 3);
        System.out.println("Исходный список: " + numbers);
        
        Queue<Integer> queue = ListToQueue.buildMirrorQueue(numbers);
        
        System.out.println("Результирующая очередь: " + queue);
        System.out.println("Размер очереди: " + queue.size());
        
        System.out.println("\nИзвлечение элементов из очереди (FIFO):");
        while (!queue.isEmpty()) {
            System.out.println("  Извлекаем: " + queue.poll());
            System.out.println("  Оставшиеся: " + queue);
        }
    }
    private static void task7() {
        System.err.println("Задача 1:");
        List<Point> points = Arrays.asList(
                new Point(1, 2),
                new Point(2, -3),
                new Point(1, 2),
                new Point(3, -5),
                new Point(2, 4)
        );

        Polyline polyline = PolylineBuilder.buildPolyline(points);
        System.out.println(polyline);


        System.out.print("Задача 2. Введите путь к файлу: ");
        String filePath = scanner.nextLine();

        try {
            Map<Integer, List<String>> grouped = PeopleFileReader.readAndGroupPeople(filePath);
            System.out.println(grouped);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filePath);
        }
    }
}