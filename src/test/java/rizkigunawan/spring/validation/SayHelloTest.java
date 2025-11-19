package rizkigunawan.spring.validation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.validation.ConstraintViolationException;
import rizkigunawan.spring.validation.helper.SayHello;

@SpringBootTest
public class SayHelloTest {
    
    @Autowired
    private SayHello sayHello;

    @Test
    void testSuccess() {
        String text = sayHello.sayHello("Rizki");
        Assertions.assertEquals("Hello Rizki", text);
    }
    
    @Test
    void testFail() {
        Assertions.assertThrows(ConstraintViolationException.class, () -> {
            sayHello.sayHello("");
        });
    }

}
