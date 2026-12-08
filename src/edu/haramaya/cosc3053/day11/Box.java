
package edu.haramaya.cosc3053.day11;

public class Box<T> {

    private T content;

    // TODO 11.1: Implement set(T content)
    public void set(T content) {
        this.content = content;
    }

    // TODO 11.2: Implement get()
    public T get() {
        return content;
    }

    // Check whether the box is empty
    public boolean isEmpty() {
        return content == null;
    }

    public static void main(String[] args) {

        // Create a Box that stores String values
        Box<String> strBox = new Box<>();

        // Store a value
        strBox.set("Haramaya University");

        // Retrieve and display the value
        System.out.println("Box Value: " + strBox.get());
    }
}

