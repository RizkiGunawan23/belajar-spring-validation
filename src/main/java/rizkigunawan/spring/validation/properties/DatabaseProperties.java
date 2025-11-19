package rizkigunawan.spring.validation.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@ConfigurationProperties("spring.database")
@Validated
@Getter
@Setter
public class DatabaseProperties {
    
    @NotBlank
    private String username;

    @NotBlank
    private String password;

}
