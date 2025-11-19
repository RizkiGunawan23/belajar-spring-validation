package rizkigunawan.spring.validation.helper;

import org.springframework.stereotype.Component;

@Component
public class StringHelper {
    
    public boolean isPalindrome(String text) {
        String reversedText = new StringBuilder(text).reverse().toString();
        return text.equals(reversedText);
    }
    
}
