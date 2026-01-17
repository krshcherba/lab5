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