import java.util.*;
import java.util.regex.*;

public class bai02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<String, Boolean> map = new HashMap<>();

        String input = sc.nextLine();
        String[] emails = input.split(";");

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        Pattern pattern = Pattern.compile(regex);

        int hopLe = 0;
        int khongHopLe = 0;

        for (String email : emails) {
            Matcher matcher = pattern.matcher(email.trim());
            boolean valid = matcher.matches();
            map.put(email.trim(), valid);

            if (valid) {
                hopLe++;
            } else {
                khongHopLe++;
            }
        }

        System.out.println("Tong email: " + map.size());
        System.out.println("Email hop le: " + hopLe);
        System.out.println("Email khong hop le: " + khongHopLe);
    }
}