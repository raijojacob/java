package Tutorial6;

class Car {
    private String model;
    public Car(String model) {
        this.model=model;
    }
    public void showModel() {
        System.out.println("Model: "+model);
    }}

public class CarMain {
    public static void main(String[] args) {
        Car myCar = new Car("Hyundai Zantro");
        myCar.showModel();
    }
}
