package org.qmul.lab;

public class UtilityService {

    public String greet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        return "Hello, " + name + "!";
    }

    public int add(int a, int b) {
        return a + b;
    }
}
