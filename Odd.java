
    import java.util.*;

public class Odd {
    public static void main(String[] args) {
        int[] arr = {11, 24, 35, 46, 58};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

