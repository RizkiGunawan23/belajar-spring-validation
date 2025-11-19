package rizkigunawan.spring.validation.helper;

import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;

// Otomatis throw ConstraintViolationException ketika ada error.
// Bisa ditulis di interface atau di class implementasinya.
@Validated
public interface ISayHello {
    
    public String sayHello(@NotBlank String name);

}
