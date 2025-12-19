package org.example;

public class Main {
    public static void main(String[] args) {
        primative_type_in_patterns();
    }

    private static void primative_type_in_patterns() {
        // this now works in java 25 with preview feature enabled
        int i = 42;
        if(i instanceof int){
            System.out.println("i is an instance of int");
        }
    }

}