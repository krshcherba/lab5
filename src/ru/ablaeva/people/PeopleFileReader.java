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
