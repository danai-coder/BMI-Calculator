public class Main {
    public static void main(String[] args) {
        BMICalculator calculateBMI = new BMICalculator();
        double calculateInMetric = calculateBMI.BMICalculatorMetric(65,1.75);
        double calculateInImperial = calculateBMI.BMICalculatorImperial(143,68);


        System.out.println("My BMI in metric units is: " + calculateInMetric);
        System.out.println("My BMI in imperial units is: " + calculateInImperial);
    }
}