import java.util.ArrayList;
public class array_list {
    public static void main(String[] args) {
        ArrayList<String> car = new ArrayList<String>();
        car.add("Suzuki");
        car.add("Lamborghini");
        car.add("Mahindra");
        car.add("Mahi");
        car.add(3,"Porsche");
        System.out.println(car.get(3));
        System.out.println(car.contains("Mahindra"));
        System.out.println(car.getLast());
        System.out.println(car);

    }
}
