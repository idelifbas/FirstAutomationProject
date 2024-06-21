import org.example.Calculator;
import org.junit.jupiter.api.*;

public class CalculatorTests {

    Calculator calculate;

    @BeforeAll
    public static void setupClass(){
        System.out.println("Setup class metodu çalıştırıldı");
    }
    @BeforeEach
    public void setup(){
        calculate = new Calculator();
        System.out.println("Setup metodu çalıştırıldı");
    }
    @Test
    public void sumTest(){

        double sumResult = calculate.sum(1.5,3.6);
        Assertions.assertEquals(5.1, sumResult);

    }
    @Disabled("Çıkarma sonucunda hata mevcut")
    @Test
    public void minusTest(){

        double minusResult = calculate.substract(5.8,3.5);

        Assertions.assertEquals(2.0, minusResult);
    }
    @Test
    public void multiTest(){

        double multiResult = calculate.multi(2.0,3.0);
        Assertions.assertEquals(6.0,multiResult);

    }

    @AfterEach
    public void teardown(){
        System.out.println("Teardown methodu çalıştı");
    }

    @AfterAll
    public  static void teardownClass(){
        System.out.println("Teardown class methodu çalıştı");

    }
}
