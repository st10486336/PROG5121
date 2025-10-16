package poe_p1;

import javax.swing.JOptionPane;
import java.util.Random;

/**
 * @author RC_Student_lab
 */
public class Message {
    private String messageId;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;
    private boolean sent;
    private boolean stored;
    
    private static int totalMessages = 0;
    private static int sentMessagesCount = 0;
    
    public Message(int messageNum) {
        this.messageNumber = messageNum;
        this.messageId = generateMessageId();
        this.sent = false;
        this.stored = false;
    }
    
    // random 10-digit message ID generator
    private String generateMessageId() {
        Random rand = new Random();
        long id = 1000000000L + (long)(rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }
    
    public boolean checkMessageID() {
        return messageId != null && messageId.length() == 10;
    }
    
    public int checkRecipientCell(String recipient) {
        Validator validator = new Validator();
        if (validator.checkCellPhoneNumber(recipient)) {
            this.recipient = recipient;
            return 1; // Success
        } else {
            return -1; // Fail
        }
    }
    
    public String createMessageHash() {
        if (message == null || message.isEmpty()) {
            return "00:0:EMPTY";
        }
        
        //first two digits of message ID
        String idPart = messageId.substring(0, 2);
        
        //first and last words of message
        String[] words = message.split("\\s+");
        String firstWord = words.length > 0 ? words[0].replaceAll("[^a-zA-Z]", "").toUpperCase() : "";
        String lastWord = words.length > 0 ? words[words.length - 1].replaceAll("[^a-zA-Z]", "").toUpperCase() : "";
        
        this.messageHash = idPart + ":" + messageNumber + ":" + firstWord + lastWord;
        return this.messageHash;
    }
    
    public String sentMessage() {
        String[] options = {"Send Message", "Disregard Message", "Store Message to send later"};
        int choice = JOptionPane.showOptionDialog(null,
            "Choose an action for this message:",
            "Message Action",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
        
        switch (choice) {
            case 0: // Send
                this.sent = true;
                sentMessagesCount++;
                totalMessages++;
                return "Message successfully sent.";
            case 1: // Disregard
                return "Press 0 to delete message.";
            case 2: // Store
                this.stored = true;
                totalMessages++;
                return "Message successfully stored.";
            default:
                return "Message action cancelled.";
        }
    }
    
    public String printMessages() {
        return "MessageID: " + messageId + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + message + "\n" +
               "Status: " + (sent ? "Sent" : stored ? "Stored" : "Draft");
    }
    
    public int returnTotalMessages() {
        return sentMessagesCount;
    }
    
    public String storeMessage() {
        String json = String.format(
            "{\"messageId\": \"%s\", \"messageNumber\": %d, \"recipient\": \"%s\", \"message\": \"%s\", \"messageHash\": \"%s\"}",
            messageId, messageNumber, recipient, message, messageHash
        );
        
        return json;
    }

    public void setMessage(String message) {
        this.message = message;
    }
    
    public String getMessage() {
        return message;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getMessageId() {
        return messageId;
    }
    
    public String getMessageHash() {
        return messageHash;
    }
    
    public boolean isSent() {
        return sent;
    }
    
    public static int getTotalSentMessages() {
        return sentMessagesCount;
    }
}