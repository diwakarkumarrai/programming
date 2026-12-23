import java.util.HashSet;
public class hash_set {
    public static void main(String[] args) {
        HashSet<String> car = new HashSet<String>();
        car.add("Suzuki");
        car.add("Lamborghini");
        car.add("Mahindra");
        car.add("Mahi");
        car.add("Mahindra");

        System.out.println(car.contains("Mahindra"));
        System.out.println(car);
        System.out.println(car.size());
        //car.clear();
        System.out.println(car.isEmpty());
        System.out.println(car.remove("Suzuki"));
        System.out.println(car);



    }
}
