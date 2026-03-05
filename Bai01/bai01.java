import java.util.*;

public class bai01 {

    static class Product {
        String name;
        double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> list = new ArrayList<>();
        Set<Double> set = new HashSet<>();

        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine();
            double price = sc.nextDouble();
            sc.nextLine();
            list.add(new Product(name, price));
            set.add(price);
        }

        double sum = 0;
        int tren1tr = 0;
        int duoi100k = 0;

        for (Product p : list) {
            sum += p.price;
            if (p.price > 1000000) tren1tr++;
            if (p.price < 100000) duoi100k++;
        }

        System.out.println(sum);
        System.out.println(sum / list.size());
        System.out.println(tren1tr);
        System.out.println(duoi100k);

        for (double price : set) {
            System.out.println(price);
        }
    }
}