package L02_;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PasswordValidatorTest {

	@Test
    public void testIsLongEnough() {
        assertTrue(PasswordValidator.isLongEnough("abcdefgh"));
        assertFalse(PasswordValidator.isLongEnough("abc"));
    }

    @Test
    public void testIsAlphaNumeric() {
        assertTrue(PasswordValidator.isAlphaNumeric("abc123XYZ"));
        assertFalse(PasswordValidator.isAlphaNumeric("abc 123")); // 含空格
        assertFalse(PasswordValidator.isAlphaNumeric("abc!@#")); // 含特殊字符
    }

    @Test
    public void testHasUpperCase() {
        assertTrue(PasswordValidator.hasUpperCase("Abc"));
        assertFalse(PasswordValidator.hasUpperCase("abc"));
    }

    @Test
    public void testHasLowerCase() {
        assertTrue(PasswordValidator.hasLowerCase("Abc"));
        assertFalse(PasswordValidator.hasLowerCase("ABC"));
    }

    @Test
    public void testHasDigit() {
        assertTrue(PasswordValidator.hasDigit("abc123"));
        assertFalse(PasswordValidator.hasDigit("abcABC"));
    }

    @Test
    public void testContainsPassword() {
        assertTrue(PasswordValidator.containsPassword("mypassword123"));
        assertTrue(PasswordValidator.containsPassword("MyDrowssap!"));
        assertFalse(PasswordValidator.containsPassword("secure123"));
    }

}
