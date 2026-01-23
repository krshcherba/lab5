# Аблаева Карина ИТ-3,4-2024 Лабораторная №3

# Задание 1
## Задача 1
### Шаблоны
В	класс	Дробь,	добавить	интерфейс	на	два	метода:	получение	вещественного	значения,	установка	
числителя	и	установка	знаменателя.	
Сгенерировать	такую	версию	дроби,	которая	будет	кэшировать	вычисление	вещественного	
значения.	
Если	раннее	в	вашем	варианте	не	было	Дроби,	то	создайте	сущность Дробь	со	следующими	
особенностями:	
• Имеет	числитель:	целое	число	
• Имеет	знаменатель:	целое	число	
• Дробь	может	быть	создана	с	указанием	числителя	и	знаменателя		
• Может	вернуть	строковое	представление	вида	“числитель/знаменатель”	
• Необходимо корректно обрабатывать отрицательные значения. Учтите, что знаменатель не может 
быть отрицательным. 	
• Переопределите	метод	сравнения	объектов	по	состоянию	таким	образом,	чтобы	две	дроби	
считались	одинаковыми	тогда,	когда	у	них	одинаковые	значения	числителя	и	знаменателя.	
### Алгоритм решения
    package ru.ablaeva.arithmetic;

    public class CachedFraction implements InnerFraction {
        private Fraction fraction;
        private Double cachedValue;
        private boolean isCacheValid;
        
        public CachedFraction(int numerator, int denominator) {
            this.fraction = new Fraction(numerator, denominator);
            this.isCacheValid = false;
            this.cachedValue = null;
        }
        
        public CachedFraction(Fraction fraction) {
            this.fraction = fraction;
            this.isCacheValid = false;
            this.cachedValue = null;
        }
        
        public CachedFraction() {
            this(0, 1);
        }
        
        @Override
        public double getValue() {
            if (!isCacheValid) {
                cachedValue = fraction.getValue();
                isCacheValid = true;
            }
            return cachedValue;
        }
        
        @Override
        public void setNumerator(int n) {
            fraction.setNumerator(n);
            invalidateCache();
        }
        
        @Override
        public void setDenominator(int d) {
            fraction.setDenominator(d);
            invalidateCache();
        }
        
        private void invalidateCache() {
            isCacheValid = false;
            cachedValue = null;
        }
        
        public int getNumerator() {
            return fraction.getNumerator();
        }
        
        public int getDenominator() {
            return fraction.getDenominator();
        }
        
        public void invalidate() {
            invalidateCache();
        }
        
        public boolean isCacheValid() {
            return isCacheValid;
        }
        
        @Override
        public String toString() {
            return fraction.toString();
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            
            CachedFraction other = (CachedFraction) obj;
            return fraction.equals(other.fraction);
        }
        
        @Override
        public int hashCode() {
            return fraction.hashCode();
        }
    }


# Задание 2
## Задача 1
### Количество мяуканий
Необходимо воспользоваться классом Кот и методом принимающим всех мяукающих из задачи 2.5.4. 
Необходимо таким образом передать кота в указанный метод, что бы после окончания его работы 
узнать сколько раз мяукал кот за время его работы. На рисунке показан пример работы. Перед вызовом 
метода создаем кота, отправляем ссылку на кота в метод, после окончания его работы выводим 
количество мяуканий на экран. Кота изменять нельзя. 
Если	раннее	в	вашем	варианте	не	было	Кота,	то	создайте		
1. сущность	Кот,	которая	описывается	следующим	образом:	
• Имеет	Имя	(строка)	
• Для	создания	необходимо	указать	имя	кота.	
• Может	быть	приведен	к	текстовой	форме	вида:	“кот:	Имя”	
• Может	помяукать,	что	приводит	к	выводу	на	экран	следующего	текста:	“Имя:	мяу!”,	
вызвать	мяуканье	можно	без	параметров.	
2. интерфейс	Мяуканье: разработайте метод, который принимает набор объектов способных 
мяукать и вызывает мяуканье у каждого объекта. Мяукающие объекты должны иметь метод со 
следующей сигнатурой: 
public void meow(); 
### Алгоритм решения
    public interface Meowable {
        void meow();
    }

    public class MeowService {
        public static void makeAllMeow(Meowable[] meowables) {
            if (meowables == null) {
                return;
            }

            for (Meowable meowable : meowables) {
                if (meowable != null) {
                    meowable.meow();
                }
            }
        }
    }


# Задание 3
## Задача 3
### Список
Даны	упорядоченные	списки	L1	и	L2.	Вставить	элементы	списка	L2	в	список	L1,	не	нарушая	его	
упорядоченности.	
### Алгоритм решения
    package ru.ablaeva.main;

    import java.util.*;

    public class ListToQueue {
        public static <T> Queue<T> buildMirrorQueue(List<T> list) {
            Queue<T> queue = new LinkedList<>();
            
            if (list == null || list.isEmpty()) {
                return queue;
            }
            
            for (T element : list) {
                queue.offer(element);
            }
            
            for (int i = list.size() - 1; i >= 0; i--) {
                queue.offer(list.get(i));
            }
            
            return queue;
        }
    }


# Задание 4
## Задача 3
### Мап
На	вход	программы	подаются	сведения	о	результатах	соревнований	по	школьному	многоборью.	
Многоборье	состоит	из	соревнований	по	четырем	видам	спорта,	участие	в	каждом	из	которых	
оценивается	баллами	от	0	до	10	(0	баллов	получает	ученик,	не	принимавший	участия	в	
соревнованиях	по	данному	виду	спорта).	Победители	определяются	по	наибольшей	сумме	
набранных	баллов.	Известно,	что	общее	количество	участников	соревнований	не	превосходит	
100.	
В	первой	строке	вводится	количество	учеников,	принимавших	участие	в	соревнованиях,	N.	Далее	
следуют	N	строк,	имеющих	следующий	формат:	
<Фамилия><Имя><Баллы>	
Здесь	<Фамилия>–	строка,	состоящая	не	более	чем	из	20	символов;<Имя>–	строка,	состоящая	не	
более	чем	из	15	символов;<Баллы>	-	строка,	содержащая	четыре	целых	числа,	разделенных	
пробелом,	соответствующих	баллам,	полученным	на	соревнованиях	по	каждому	из	четырех	
видов	спорта.	При	этом	<Фамилия>	и	<Имя>,	<Имя>	и	<Баллы>	разделены	одним	пробелом.	
Примеры	входных	строк:	
Иванова	Мария	5	8	6	3	
Петров	Сергей	9	9	5	7	
Напишите	программу,	которая	будет	выводить	на	экран	фамилии	и	имена	трех	лучших	
участников	многоборья.	Если	среди	остальных	участников	есть	ученики,	набравшие	то	же	
количество	баллов,	что	и	один	из	трех	лучших,	то	их	фамилии	и	имена	также	следует	вывести.	
При	этом	имена	и	фамилии	можно	выводить	в	произвольном	порядке.	
### Алгоритм решения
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


# Задание 5
## Задача 7
### Сет
Файл	содержит	текст	на	русском	языке.	Сколько	разных	букв	встречается	в	тексте?
### Алгоритм
    package ru.ablaeva.people;

    import java.io.File;
    import java.io.FileNotFoundException;
    import java.util.*;
    import java.util.stream.Collectors;

    public class PeopleFileReader {
        public static Map<Integer, List<String>> readAndGroupPeople(String filePath) throws FileNotFoundException {
            Scanner fileScanner = new Scanner(new File(filePath), "UTF-8");

            Map<Integer, List<String>> result = fileScanner.tokens()
                    .filter(line -> !line.isBlank())             
                    .map(line -> line.split(":", 2))            
                    .filter(parts -> parts.length == 2 && !parts[1].isBlank()) 
                    .map(parts -> new AbstractMap.SimpleEntry<>(
                            Integer.parseInt(parts[1].trim()),  
                            capitalize(parts[0].trim())          
                    ))
                    .collect(Collectors.groupingBy(
                            Map.Entry::getKey,
                            LinkedHashMap::new,                   
                            Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                    ));

            fileScanner.close();
            return result;
        }

        private static String capitalize(String name) {
            if (name.isEmpty()) return name;
            return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        }
    }


# Задание 6
## Задача 2
### Очередь
По	списку	L	построить	очередь	(например,	по	списку	из	элементов	1,	2,	3	требуется	построить	
очередь	из	элементов	1,	2,	3,	3,	2,	1).
### Алгоритм решения
    package ru.ablaeva.main;

    import java.util.*;

    public class ListToQueue {
        public static <T> Queue<T> buildMirrorQueue(List<T> list) {
            Queue<T> queue = new LinkedList<>();
            
            if (list == null || list.isEmpty()) {
                return queue;
            }
            
            for (T element : list) {
                queue.offer(element);
            }
            
            for (int i = list.size() - 1; i >= 0; i--) {
                queue.offer(list.get(i));
            }
            
            return queue;
        }
    }


# Задание 7
## Задача 1
Необходимо	написать	стрим:	
Дан	набор	объектов	типа	Point,	необходимо	взять	все	Point	в	разных	координатах,	убрать	с	
одинаковыми	X,Y,	отсортировать	по	X,	отрицательные	Y	сделать	положительными	и	собрать	это	
все	в	ломаную	(объект	типа	Polyline)
### Алгоритм решения
    package ru.ablaeva.geometry;

    import java.util.*;
    import java.util.stream.Collectors;

    public class PolylineBuilder {

        public static Polyline buildPolyline(List<Point> points) {
            Set<String> seen = new HashSet<>();

            Point[] uniqueSortedPoints = points.stream()
                    .filter(p -> seen.add(p.getX() + "," + p.getY()))
                    .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                    .sorted(Comparator.comparingInt(Point::getX))
                    .toArray(Point[]::new);

            if (uniqueSortedPoints.length < 2) {
                throw new IllegalArgumentException("Недостаточно уникальных точек для построения ломаной");
            }

            return new Polyline(uniqueSortedPoints);
        }
    }


## Задача 2
Дан	текстовый	файл	со	строками,	содержащими	имя	человека	и	его	номер	в	следующей	форме:	
Вася:5	
Петя:3	
Аня:5	
Номера	людей	могут	повторяться.	У	каких-то	людей	может	не	быть	номера.	
Необходимо	написать	стрим	выполняющую	следующее:	
читаются	все	люди	из	файла,	все	имена	приводится	к	нижнему	регистру,	но	с	первой	буквой	в	
верхнем	регистре,	убираем	из	перечня	всех	людей	без	номеров,	а	имена	оставшихся	группируются	
по	их	номеру:	
[5:[Вася,	Аня],	3:[Петя]]	
### Алгоритм решения
    package ru.ablaeva.people;

    import java.io.File;
    import java.io.FileNotFoundException;
    import java.util.*;
    import java.util.stream.Collectors;

    public class PeopleFileReader {
        public static Map<Integer, List<String>> readAndGroupPeople(String filePath) throws FileNotFoundException {
            Scanner fileScanner = new Scanner(new File(filePath), "UTF-8");

            Map<Integer, List<String>> result = fileScanner.tokens()
                    .filter(line -> !line.isBlank())             
                    .map(line -> line.split(":", 2))            
                    .filter(parts -> parts.length == 2 && !parts[1].isBlank()) 
                    .map(parts -> new AbstractMap.SimpleEntry<>(
                            Integer.parseInt(parts[1].trim()),  
                            capitalize(parts[0].trim())          
                    ))
                    .collect(Collectors.groupingBy(
                            Map.Entry::getKey,
                            LinkedHashMap::new,                   
                            Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                    ));

            fileScanner.close();
            return result;
        }

        private static String capitalize(String name) {
            if (name.isEmpty()) return name;
            return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
        }
    }