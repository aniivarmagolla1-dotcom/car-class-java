class car {
    int speed;
    String model;
    String name;

    void start() {
        System.out.println("The car move at 120kmph");
    }
}

public class CarMain {
    public static void main(String[] args) {

        car c = new car();
        c.model = "petrol";
        c.start();
    }
}
