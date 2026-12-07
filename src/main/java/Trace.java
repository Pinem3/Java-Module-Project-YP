import java.util.ArrayList;
import java.util.Iterator;

public class Trace {
    int time = 24;
    void winner(ArrayList<Car> cars) {
        Car winner = cars.getFirst();

        for (Car nextCar : cars) {
            if (winner.speed <= nextCar.speed) {
                winner = nextCar;
            }
        }
        System.out.println("Победитель: " + winner.name + "!!!");
        System.out.println("Пройденный путь: " + (winner.speed*time) + " км");
    }

}
