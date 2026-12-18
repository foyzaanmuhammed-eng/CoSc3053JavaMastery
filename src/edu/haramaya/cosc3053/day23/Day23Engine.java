
package edu.haramaya.cosc3053.day23;

public class Day23Engine {

    // Custom resource implementing AutoCloseable
    static class MyResource implements AutoCloseable {

        private boolean closed = false;

        public void performTask() {

            if (closed) {
                throw new IllegalStateException(
                        "Resource is already closed!"
                );
            }

            System.out.println("Resource task executed.");
        }

        public boolean isClosed() {
            return closed;
        }

        @Override
        public void close() {

            closed = true;

            System.out.println("Resource closed automatically.");
        }
    }

    public static void main(String[] args) {

        // TODO 23.1: Initialize core components
        MyResource resource;

        // TODO 23.2: Execute task logic
        try (MyResource myResource = new MyResource()) {

            resource = myResource;

            myResource.performTask();

        } // Java automatically calls close() here.

        // Validate resource closure
        if (!resource.isClosed()) {

            throw new IllegalStateException(
                    "Resource was not closed!"
            );
        }

        // TODO 23.3: Output confirmation results
        System.out.println(
                "=== DAY 23: TRY-WITH-RESOURCES & AUTOCLOSEABLE RESOURCE SAFETY ==="
        );

        System.out.println(
                "Execution Completed Successfully."
        );
    }
}
