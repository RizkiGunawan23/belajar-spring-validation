package rizkigunawan.spring.validation;

import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import rizkigunawan.spring.validation.data.Foo;

@SpringBootTest
public class PalindromeTest {
    
    @Autowired
    private Validator validator;

    @Test
    void palindromeSuccess() {
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("rizki"));
        Assertions.assertFalse(constraintViolations.isEmpty());
        Assertions.assertEquals(1, constraintViolations.size());
    }

    @Test
    void palindromeFail() {
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("katak"));
        Assertions.assertTrue(constraintViolations.isEmpty());
        Assertions.assertEquals(0, constraintViolations.size());
    }
    
    @Test
    void palindromeFailMessage() {
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("rizki"));
        Assertions.assertFalse(constraintViolations.isEmpty());
        Assertions.assertEquals(1, constraintViolations.size());

        String message = constraintViolations.stream().findFirst().get().getMessage();
        Assertions.assertEquals("Data bukan palindrom", message);
    }

}
