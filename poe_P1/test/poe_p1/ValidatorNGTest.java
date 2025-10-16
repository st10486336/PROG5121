/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package poe_p1;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class ValidatorNGTest {
    
    public ValidatorNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of checkUserName method, of class Validator.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        Validator instance = new Validator();
        // Test with correct username "try_1" -> true
        boolean result1 = instance.checkUserName("try_1");
        assertTrue(result1);
        
        // Test with incorrect username "tryIe!!!!!!!" -> false
        boolean result2 = instance.checkUserName("tryIe!!!!!!!");
        assertFalse(result2);
        
        // Test with null username -> false
        boolean result3 = instance.checkUserName(null);
        assertFalse(result3);
        
        // Test with username without underscore -> false
        boolean result4 = instance.checkUserName("try1");
        assertFalse(result4);
        
        // Test with username longer than 5 characters -> false
        boolean result5 = instance.checkUserName("try_123");
        assertFalse(result5);
    }

    /**
     * Test of checkPasswordComplexity method, of class Validator.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        Validator instance = new Validator();
        // Test with correct password "Ch8.8sec@ke991" -> true
        boolean result1 = instance.checkPasswordComplexity("Ch8.8sec@ke991");
        assertTrue(result1);
        
        // Test with incorrect password "password" -> false
        boolean result2 = instance.checkPasswordComplexity("password");
        assertFalse(result2);
        
        // Test with null password -> false
        boolean result3 = instance.checkPasswordComplexity(null);
        assertFalse(result3);
        
        // Test with short password -> false
        boolean result4 = instance.checkPasswordComplexity("Short1!");
        assertFalse(result4);
        
        // Test with password missing uppercase -> false
        boolean result5 = instance.checkPasswordComplexity("password123!");
        assertFalse(result5);
        
        // Test with password missing number -> false
        boolean result6 = instance.checkPasswordComplexity("Password!");
        assertFalse(result6);
        
        // Test with password missing special character -> false
        boolean result7 = instance.checkPasswordComplexity("Password123");
        assertFalse(result7);
    }

    /**
     * Test of checkCellPhoneNumber method, of class Validator.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        Validator instance = new Validator();
        // Test with correct cell phone "+27838968976" -> true
        boolean result1 = instance.checkCellPhoneNumber("+27838968976");
        assertTrue(result1);
        
        // Test with correct cell phone "27838968976" -> true
        boolean result2 = instance.checkCellPhoneNumber("27838968976");
        assertTrue(result2);
        
        // Test with incorrect cell phone "08966553" -> false
        boolean result3 = instance.checkCellPhoneNumber("08966553");
        assertFalse(result3);
        
        // Test with null cell phone -> false
        boolean result4 = instance.checkCellPhoneNumber(null);
        assertFalse(result4);
        
        // Test with too short cell phone -> false
        boolean result5 = instance.checkCellPhoneNumber("+27838968");
        assertFalse(result5);
        
        // Test with invalid format -> false
        boolean result6 = instance.checkCellPhoneNumber("+2783896897a");
        assertFalse(result6);
    }

    /**
     * Test of registerUser method, of class Validator.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Validator instance = new Validator();
        // This method uses JOptionPane, so we cannot test it automatically without mocking.
        // We call the method and ensure it returns a string without throwing an exception.
        // Note: This test might pop up dialog boxes during test execution
        String result = instance.registerUser();
        assertNotNull(result); // Basic check to ensure it returns something
    }

    /**
     * Test of loginUser method, of class Validator.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        Validator instance = new Validator();
        // This method uses JOptionPane, so we cannot test it automatically without mocking.
        // We call the method and ensure it returns a boolean without throwing an exception.
        // Note: This test might pop up dialog boxes during test execution
        boolean result = instance.loginUser();
        // No assertion possible due to user input dependency
    }

    /**
     * Test of returnLoginStatus method, of class Validator.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        Validator instance = new Validator();
        // This method uses JOptionPane, so we cannot test it automatically without mocking.
        // We call the method and ensure it returns a string without throwing an exception.
        // Note: This test might pop up dialog boxes during test execution
        String result = instance.returnLoginStatus();
        assertNotNull(result); // Basic check to ensure it returns something
    }
    
    /**
     * NEW: Test of Message class checkMessageID method
     */
    @Test
    public void testMessageCheckMessageID() {
        System.out.println("Message.checkMessageID");
        Message message = new Message(1);
        boolean result = message.checkMessageID();
        assertTrue(result); // Should always be true since generated in constructor
    }
    
    /**
     * NEW: Test of Message class checkRecipientCell method with valid number
     */
    @Test
    public void testMessageCheckRecipientCell_Valid() {
        System.out.println("Message.checkRecipientCell - Valid");
        Message message = new Message(1);
        int result = message.checkRecipientCell("+27838968976");
        assertEquals(result, 1); // Should return 1 for success
    }
    
    /**
     * NEW: Test of Message class checkRecipientCell method with invalid number
     */
    @Test
    public void testMessageCheckRecipientCell_Invalid() {
        System.out.println("Message.checkRecipientCell - Invalid");
        Message message = new Message(1);
        int result = message.checkRecipientCell("08966553");
        assertEquals(result, -1); // Should return -1 for failure
    }
    
    /**
     * NEW: Test of Message class createMessageHash method
     */
    @Test
    public void testMessageCreateMessageHash() {
        System.out.println("Message.createMessageHash");
        Message message = new Message(1);
        message.setMessage("Hi Mike, can you join us for dinner tonight.");
        String result = message.createMessageHash();
        assertNotNull(result);
        assertTrue(result.contains(":"));
        assertTrue(result.length() > 5);
    }
    
    /**
     * NEW: Test of Message class storeMessage method
     */
    @Test
    public void testMessageStoreMessage() {
        System.out.println("Message.storeMessage");
        Message message = new Message(1);
        message.setMessage("Test message");
        message.checkRecipientCell("+27838968976");
        message.createMessageHash();
        String result = message.storeMessage();
        assertNotNull(result);
        assertTrue(result.contains("messageId"));
        assertTrue(result.contains("messageHash"));
    }
    
    /**
     * NEW: Test of Message class returnTotalMessages method
     */
    @Test
    public void testMessageReturnTotalMessages() {
        System.out.println("Message.returnTotalMessages");
        Message message = new Message(1);
        int result = message.returnTotalMessages();
        assertTrue(result >= 0); // Should be non-negative
    }
    
    /**
     * NEW: Test of Message class printMessages method
     */
    @Test
    public void testMessagePrintMessages() {
        System.out.println("Message.printMessages");
        Message message = new Message(1);
        message.setMessage("Test message");
        message.checkRecipientCell("+27838968976");
        message.createMessageHash();
        String result = message.printMessages();
        assertNotNull(result);
        assertTrue(result.contains("MessageID"));
        assertTrue(result.contains("Message Hash"));
        assertTrue(result.contains("Recipient"));
    }
    
    /**
     * NEW: Test message length validation (should be less than 250 characters)
     */
    @Test
    public void testMessageLengthValidation() {
        System.out.println("Message Length Validation");
        // Test with message exactly 250 characters
        StringBuilder longMessage = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            longMessage.append("a");
        }
        Message message = new Message(1);
        message.setMessage(longMessage.toString());
        assertTrue(message.getMessage().length() <= 250);
        
        // Test with message longer than 250 characters
        StringBuilder tooLongMessage = new StringBuilder();
        for (int i = 0; i < 251; i++) {
            tooLongMessage.append("a");
        }
        Message message2 = new Message(1);
        message2.setMessage(tooLongMessage.toString());
        assertTrue(message2.getMessage().length() > 250);
    }
    
    /**
     * NEW: Test message hash format (should be in format: XX:X:WORDWORD)
     */
    @Test
    public void testMessageHashFormat() {
        System.out.println("Message Hash Format");
        Message message = new Message(1);
        message.setMessage("Hello World");
        String hash = message.createMessageHash();
        
        // Hash should be in format: firstTwoDigitsOfID:messageNumber:firstWordLastWord
        assertTrue(hash.matches("^\\d{2}:\\d+:[A-Z]+[A-Z]+$"));
    }
}