public class BMICalculator {
    public double BMICalculatorMetric(double weightInKg,
    double heightInMeters){

        return   weightInKg / (heightInMeters * heightInMeters);

    }
    public double BMICalculatorImperial(double weightInPounds,
    double heightInInches){

        return   weightInPounds / (heightInInches * heightInInches)* 703;
    }
}
