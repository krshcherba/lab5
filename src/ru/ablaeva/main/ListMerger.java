package ru.ablaeva.main;

import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

public class ListMerger {
    public static <T extends Comparable<T>> void mergeInto(List<T> l1, List<T> l2) {
        // if (l2 == null || l2.isEmpty()) {
        //     return;
        // }

        // List<T> result = new ArrayList<>();
        // int i = 0;
        // int j = 0;

        // while (i < l1.size() && j < l2.size()) {
        //     if (l1.get(i).compareTo(l2.get(j)) <= 0) {
        //         result.add(l1.get(i));
        //         i++;
        //     }
        //     else {
        //         result.add(l2.get(j));
        //         j++;
        //     }
        // }

        // while (i < l1.size()) {
        //     result.add(l1.get(i));
        //     i++;
        // }

        // while (j < l2.size()) {
        //     result.add(l2.get(j));
        //     j++;
        // }

        // l1.clear();
        // l1.addAll(result);
        
        l1.addAll(l2);
        Collections.sort(l1);
    }
}
