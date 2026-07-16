 package Day9.ClassTask;

public class Car {
    public static void main(String[] args){
        car c1 = new car();

        c1.accelerated();
        c1.accelerated();
        c1.accelerated();
        c1.accelerated();
        c1.accelerated();
    }
}
class car {
    String brand = "BMW";
    String model = "M4 Series";
    int speed = 0;
    int maxspeed = 40;

    void accelerated() {
    if(speed > 40){
        System.out.print("Speed is already in 40 kms");
        }else{

            speed = speed + 10;
            System.out.print("Speed of the car is:"+speed);
        }
    }
}
