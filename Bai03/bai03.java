import java.util.*;

public class bai03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        String s = sc.nextLine();
        String[] arr = s.split(" ");

        stack.push(Integer.parseInt(arr[0]));

        for (int i = 1; i < arr.length; i += 2) {
            int a = stack.pop();
            int b = Integer.parseInt(arr[i + 1]);

            if (arr[i].equals("+")) {
                stack.push(a + b);
            } else if (arr[i].equals("-")) {
                stack.push(a - b);
            }
        }

        System.out.println(stack.pop());
    }
}