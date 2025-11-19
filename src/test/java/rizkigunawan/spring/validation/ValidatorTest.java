package rizkigunawan.spring.validation;

import java.util.Set;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import rizkigunawan.spring.validation.data.Person;

@SpringBootTest
public class ValidatorTest {
    
    // Validator untuk melakukkan validasi pada object tertentu.
    // Ini bekerja jika object tersebut menggunakan anotasi bagian dari dependency Validation.
    @Autowired
    private Validator validator;

    @Test
    void personNotValid() {
        Person person = new Person("", "");

        // Kumpulan validasi gagal.
        Set<ConstraintViolation<Person>> constraintViolations = validator.validate(person);
        Assertions.assertFalse(constraintViolations.isEmpty());
        Assertions.assertEquals(2, constraintViolations.size());
    }
    
    @Test
    void personValid() {
        Person person = new Person("P1", "Rizki Gunawan");

        Set<ConstraintViolation<Person>> constraintViolations = validator.validate(person);
        Assertions.assertTrue(constraintViolations.isEmpty());
        Assertions.assertEquals(0, constraintViolations.size());
    }

}
