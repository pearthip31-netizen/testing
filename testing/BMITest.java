import static org.junit.Assert.assertTrue;

import java.beans.Transient;

public class BMITest {
    @Test
    public void testTC01() {
      BMI bmi = new BMI();
      assertEquals(27.77777777777778, bmi.calculateBMI(18.0, 90.0), 0.0001);
    }
    @Test
    public void testTC02() {
      BMI bmi = new BMI();
      assertEquals(6.0, bmi.calculateBMI(18.0, 100.0), 0.0001);
    }

    @Test
    public void testTC03() {
      BMI bmi = new BMI();
      assertEquals(25.0, bmi.calculateBMI(30.0, 90.0), 0.0001);
    }

    @Test
    public void testTC04() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(30.0, 120.0), 0.0001);
    }

    @Test
    public void testTC05() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(35.0, 155.0), 0.0001);
    }

    @Test
    public void testTC06() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(55.0, 150.0), 0.0001);
    }

    @Test
    public void testTC07() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(70.0, 154.0), 0.0001);
    }

    @Test
    public void testTC08() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(301.0, 175.5), 0.0001);
    }

    @Test
    public void testTC09() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(80.0, 260.0), 0.0001);
    }

    @Test
    public void testTC10() {
      BMI bmi = new BMI();
      assertEquals(0.0, bmi.calculateBMI(301.0, 260.0), 0.0001);
    }
}
