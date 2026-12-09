
package edu.haramaya.cosc3053.day14;

import java.util.List;
import java.util.function.Predicate;

public class LambdaDemo {

    // TODO 14.1: Use Predicate<Integer> to filter numbers

    public static void main(String[] args) {

        // Create a list of numbers
        List<Integer> nums = List.of(12, 45, 68, 23, 90, 11);

        // Create a Predicate to check even numbers
        Predicate<Integer> isEven = n -> n % 2 == 0;

        // Filter and display even numbers
        System.out.print("Even Numbers: ");

        nums.stream()
                .filter(isEven)
                .forEach(n -> System.out.print(n + " "));

        System.out.println();
    }
}

