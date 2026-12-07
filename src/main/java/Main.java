import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Приветствуем на гонку \"24 часа Ле-Мана\"!\nПожалуйста, выберите участников гонки.\n");
        Scanner scanner = new Scanner(System.in);
        ArrayList<Car> cars = new ArrayList<>();
        String name;
        int speed = 0;
        Trace trace = new Trace();
        for (int i = 0; i < 3; i++) {
            System.out.format("Введите название %s-го автомобиля: ", (i+1));
            name = scanner.next();
            while (speed <=0 || speed > 250) {
                System.out.format("Введите скорость %s-го автомобиля: ", (i+1));
                speed = scanner.nextInt();
                if (speed <=0 || speed > 250) {
                    System.out.println("Неверный ввод. Скорость не должна превышать 250 км/ч и быть меньше 1 км/ч");
                }
            }
            cars.add(new Car(name, speed));
            speed = 0;
        }
        trace.winner(cars);
    }
}