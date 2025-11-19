package rizkigunawan.spring.validation.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import rizkigunawan.spring.validation.validation.Palindrome;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Foo {
    
    @Palindrome
    private String bar;

}
