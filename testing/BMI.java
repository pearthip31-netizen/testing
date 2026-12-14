public class BMI {
    public static double calculateBMI(double weight, double height) {
        if (height <= 20.0 || height >= 300.0) {
            throw new IllegalArgumentException("Height must be between 20.0 and 300.0.");
        }
        if (weight <= 0 || weight >= 250.0) {
            throw new IllegalArgumentException("Weight must be between 0 and 250.0.");
        }
    
        return weight / (height * height);
    }
    public static String classifyBMI(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 22.9) {
            return "Normal weight";
        } else if (bmi >= 23.0 && bmi < 24.9) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}

