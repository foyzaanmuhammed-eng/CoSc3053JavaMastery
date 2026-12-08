
package edu.haramaya.cosc3053.day12;

import java.util.*;

public class ListSetDemo {

    public static void main(String[] args) {

        // TODO 12.1: Create ArrayList and LinkedList

        List<String> arrayList = new ArrayList<>();
        List<String> linkedList = new LinkedList<>();

        // Add elements
        arrayList.add("Abebe");
        arrayList.add("Kebede");
        arrayList.add("Almaz");

        linkedList.add("Abebe");
        linkedList.add("Kebede");
        linkedList.add("Almaz");

        // Compare random access
        System.out.println("ArrayList Element: " + arrayList.get(1));
        System.out.println("LinkedList Element: " + linkedList.get(1));

        // TODO 12.2: Demonstrate HashSet uniqueness

        Set<String> uniqueNames = new HashSet<>(
                List.of("Abebe", "Kebede", "Abebe", "Almaz")
        );

        System.out.println("HashSet Unique Elements: " + uniqueNames);

        // TODO 12.3: Demonstrate TreeSet natural sorting

        Set<String> sortedNames = new TreeSet<>(
                List.of("Kebede", "Abebe", "Almaz", "Kebede")
        );

        System.out.println("TreeSet Sorted Elements: " + sortedNames);
    }
}
