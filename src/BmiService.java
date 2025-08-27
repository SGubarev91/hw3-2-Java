public class BmiService {

    public int calculate(double height, int weight) {//height - рост в метрах, weight - вес в килограммах
        double index = weight / (Math.pow(height, 2));
        return (int) index;
    }
}