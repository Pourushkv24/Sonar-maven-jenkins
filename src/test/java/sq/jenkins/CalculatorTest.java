 package sq.jenkins;
 
 import static org.junit.jupiter.api.Assertions.*;
 import org.junit.jupiter.api.Test;

 public class CalculatorTest {

     private final Calculator calculator = new Calculator();

     @Test
     public void testAdd() {
         assertEquals(8, calculator.add(5, 3));
     }

     @Test
     public void testSubtract() {
         assertEquals(2, calculator.subtract(5, 3));
     }

     @Test
     public void testMultiply() {
         assertEquals(15, calculator.multiply(5, 3));
     }

     @Test
     public void testDivide() {
         assertEquals(2.5, calculator.divide(5, 2));
     }

     @Test
     public void testDivideByZero() {
         assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
     }
 }
