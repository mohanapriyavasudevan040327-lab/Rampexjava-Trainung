package day7.hometask;

public class NumberPattern {
        public static void main(String[] args) {

            // Upper Part
            for (int i = 1; i <= 5; i++) {
                for (int j = i; j <= 5; j++) {
                    System.out.print(j);
                }
                System.out.println();
            }

            // Lower Part
            for (int i = 4; i >= 1; i--) {
                for (int j = i; j <= 5; j++) {
                    System.out.print(j);
                }
                System.out.println();
            }
        }
    }

