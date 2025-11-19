package rizkigunawan.spring.validation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;

import rizkigunawan.spring.validation.properties.DatabaseProperties;

@SpringBootTest(classes = {
    ConfigurationPropertiesValidationTest.TestApplication.class
})
public class ConfigurationPropertiesValidationTest {
    
    @Autowired
    private DatabaseProperties databaseProperties;

    @Test
    void testSuccess() {
        Assertions.assertEquals("postgres", databaseProperties.getUsername());
        Assertions.assertEquals("postgres", databaseProperties.getPassword());
    }

    @EnableConfigurationProperties({
        DatabaseProperties.class
    })
    @SpringBootApplication
    private static class TestApplication {
    }

}
