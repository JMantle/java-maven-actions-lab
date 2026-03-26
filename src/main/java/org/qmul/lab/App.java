package org.qmul.lab;

public class App {

    public static void main(String[] args) {
        UtilityService service = new UtilityService();

        System.out.println(service.greet("World"));
        System.out.println("2 + 3 = " + service.add(2, 3));
    }
}
