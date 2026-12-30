package config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public record TestAccount(String email, String password, String username) {

    public static TestAccount load() {
        Properties properties = new Properties();
        Path file = Path.of("local-test.properties");
        if (Files.isRegularFile(file)) {
            try (Reader reader = Files.newBufferedReader(file)) {
                properties.load(reader);
            } catch (IOException e) {
                throw new IllegalStateException("Cannot read local-test.properties", e);
            }
        }
        return new TestAccount(
                value("AE_EMAIL", "email", properties),
                value("AE_PASSWORD", "password", properties),
                value("AE_USERNAME", "username", properties)
        );
    }

    private static String value(String environmentVariable, String key, Properties properties) {
        String value = System.getenv(environmentVariable);
        if (value == null || value.isBlank()) {
            value = properties.getProperty(key);
        }
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set " + environmentVariable + " or configure local-test.properties");
        }
        return value;
    }
}
