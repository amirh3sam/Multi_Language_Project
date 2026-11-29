package Java.tasks;

public class MedianNumber {

    public static void main(String[] args) {


        int a = 12;
        int b = 10;
        int c = 20;

        // a is the median when it sits between b and c (in either order).
        // >= and <= (not > and <) keep it right when two numbers are equal, e.g. 10, 10, 20 -> 10.


        boolean aIsMedian = (b >= a && a >= c) || (c >= a && a >= b);
        boolean bIsMedian = (a >= b && b >= c) || (c >= b && b >= a);
        boolean cIsMedian = !aIsMedian && !bIsMedian;
        if (aIsMedian) {
            System.out.println(a + " is the median number");
        } else if (bIsMedian) {
            System.out.println(b + " is the median number");

        }else {
            System.out.println(c + " is the median number");
        }

    }

}

