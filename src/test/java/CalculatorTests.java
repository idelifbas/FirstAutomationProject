import org.example.Calculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTests {

    @Test
    public void sumTest(){
        Calculator calculate = new Calculator();

        double sumResult = calculate.sum(1.5,3.6);
        Assertions.assertEquals(5.1, sumResult);

    }
    @Test
    public void minusTest(){
        Calculator calculate = new Calculator();
        double minusResult = calculate.substract(5.5,3.5);

        Assertions.assertEquals(2.0, minusResult);
    }
    @Test
    public void multiTest(){
        Calculator calculate = new Calculator();
        double multiResult = calculate.multi(2.0,3.0);
        Assertions.assertEquals(6.0,multiResult);

    }
}
