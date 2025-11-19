package rizkigunawan.spring.validation.validation;

import org.springframework.beans.factory.annotation.Autowired;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import rizkigunawan.spring.validation.helper.StringHelper;

public class PalindromeValidator implements ConstraintValidator<Palindrome, String> {
    
    // Bukan class dengan @Component, maka memakai @Autowired saja.
    @Autowired
    private StringHelper stringHelper;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return stringHelper.isPalindrome(value);
    }

}
