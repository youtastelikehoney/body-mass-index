public class BMIservice {

    public int calculate(double heightInMeters, double weightInKilograms) {
        double index = weightInKilograms / (heightInMeters * heightInMeters);
        return (int) index;
    }
}
