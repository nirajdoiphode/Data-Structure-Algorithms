package PracExamplesAttempt2;

public class StartPyramid {
    public static void main(String[] args) {
        int n = 5;

//
//        for (int i = 0; i < n; i++) {       //Logic by nd
//            for (int j = n; j > i; j--) {
//                System.out.print(" ");
//            }
//            for (int k = 0; k < 2 * i + 1; k++) {
//                System.out.print("*");
//
//            }
//            System.out.println();
//        }
//
//
//        //Logic by striver
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n - i - 1; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 0; j < 2 * i + 1; j++) {
//                System.out.print("*");
//            }
//            for (int j = 0; j < n - i - 1; j++) {
//                System.out.print(" ");
//            }
//            System.out.println();
//


        //Reverse Pyramid


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < 2 * n - (2 * i + 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }


    }
}
