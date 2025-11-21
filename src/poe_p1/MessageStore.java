package poe_p1;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * @author RC_Student_lab
 */
public class MessageStore {
    // Arrays to store different types of messages
    private ArrayList<Message> sentMessages;
    private ArrayList<Message> disregardedMessages;
    private ArrayList<Message> storedMessages;
    private ArrayList<String> messageHashes;
    private ArrayList<String> messageIds;
    
    public MessageStore() {
        sentMessages = new ArrayList<>();
        disregardedMessages = new ArrayList<>();
        storedMessages = new ArrayList<>();
        messageHashes = new ArrayList<>();
        messageIds = new ArrayList<>();
        populateWithTestData(); // Auto-populate when created
    }
    
    // Method to add messages to appropriate arrays based on their status
    public void addMessage(Message message) {
        if (message.isSent()) {
            sentMessages.add(message);
        } else if (message.isStored()) {
            storedMessages.add(message);
        } else {
            disregardedMessages.add(message);
        }
        
        // Always add to hash and ID arrays
        if (message.getMessageHash() != null) {
            messageHashes.add(message.getMessageHash());
        }
        if (message.getMessageId() != null) {
            messageIds.add(message.getMessageId());
        }
    }
    
    // a. Display sender and recipient of all sent messages
    public void displaySentMessagesSendersAndRecipients() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages found.");
            return;
        }
        
        StringBuilder result = new StringBuilder("Sent Messages - Recipients:\n\n");
        for (Message msg : sentMessages) {
            result.append("Recipient: ").append(msg.getRecipient())
                  .append("\n------------------------\n");
        }
        JOptionPane.showMessageDialog(null, result.toString());
    }
    
    // b. Display the longest sent message
    public void displayLongestSentMessage() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages found.");
            return;
        }
        
        Message longestMessage = sentMessages.get(0);
        for (Message msg : sentMessages) {
            if (msg.getMessage().length() > longestMessage.getMessage().length()) {
                longestMessage = msg;
            }
        }
        
        JOptionPane.showMessageDialog(null, 
            "Longest Sent Message:\n\n" +
            "Recipient: " + longestMessage.getRecipient() + "\n" +
            "Message: " + longestMessage.getMessage() + "\n" +
            "Length: " + longestMessage.getMessage().length() + " characters");
    }
    
    // c. Search for message by ID and display recipient and message
    public void searchMessageById(String messageId) {
        // Search in all message types
        for (Message msg : sentMessages) {
            if (msg.getMessageId().equals(messageId)) {
                JOptionPane.showMessageDialog(null,
                    "Message Found (Sent):\n\n" +
                    "Message ID: " + msg.getMessageId() + "\n" +
                    "Recipient: " + msg.getRecipient() + "\n" +
                    "Message: " + msg.getMessage());
                return;
            }
        }
        
        for (Message msg : storedMessages) {
            if (msg.getMessageId().equals(messageId)) {
                JOptionPane.showMessageDialog(null,
                    "Message Found (Stored):\n\n" +
                    "Message ID: " + msg.getMessageId() + "\n" +
                    "Recipient: " + msg.getRecipient() + "\n" +
                    "Message: " + msg.getMessage());
                return;
            }
        }
        
        for (Message msg : disregardedMessages) {
            if (msg.getMessageId().equals(messageId)) {
                JOptionPane.showMessageDialog(null,
                    "Message Found (Disregarded):\n\n" +
                    "Message ID: " + msg.getMessageId() + "\n" +
                    "Recipient: " + msg.getRecipient() + "\n" +
                    "Message: " + msg.getMessage());
                return;
            }
        }
        
        JOptionPane.showMessageDialog(null, "No message found with ID: " + messageId);
    }
    
    // d. Search for all messages sent to a particular recipient
    public void searchMessagesByRecipient(String recipient) {
        ArrayList<Message> foundMessages = new ArrayList<>();
        
        // Search in all arrays
        for (Message msg : sentMessages) {
            if (msg.getRecipient().equals(recipient)) {
                foundMessages.add(msg);
            }
        }
        
        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                foundMessages.add(msg);
            }
        }
        
        for (Message msg : disregardedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                foundMessages.add(msg);
            }
        }
        
        if (foundMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages found for recipient: " + recipient);
            return;
        }
        
        StringBuilder result = new StringBuilder("Messages for " + recipient + ":\n\n");
        for (int i = 0; i < foundMessages.size(); i++) {
            Message msg = foundMessages.get(i);
            result.append("Message ").append(i + 1).append(": ").append(msg.getMessage())
                  .append("\nStatus: ").append(getMessageStatus(msg))
                  .append("\n------------------------\n");
        }
        JOptionPane.showMessageDialog(null, result.toString());
    }
    
    // Helper method to get message status
    private String getMessageStatus(Message msg) {
        if (msg.isSent()) return "Sent";
        if (msg.isStored()) return "Stored";
        return "Disregarded";
    }
    
    // e. Delete a message using message hash
    public void deleteMessageByHash(String messageHash) {
        Message messageToDelete = null;
        String listType = "";
        
        // Search in all arrays
        for (Message msg : sentMessages) {
            if (msg.getMessageHash().equals(messageHash)) {
                messageToDelete = msg;
                listType = "sent";
                break;
            }
        }
        
        if (messageToDelete == null) {
            for (Message msg : storedMessages) {
                if (msg.getMessageHash().equals(messageHash)) {
                    messageToDelete = msg;
                    listType = "stored";
                    break;
                }
            }
        }
        
        if (messageToDelete == null) {
            for (Message msg : disregardedMessages) {
                if (msg.getMessageHash().equals(messageHash)) {
                    messageToDelete = msg;
                    listType = "disregarded";
                    break;
                }
            }
        }
        
        if (messageToDelete != null) {
            // Remove from the appropriate list
            switch (listType) {
                case "sent":
                    sentMessages.remove(messageToDelete);
                    break;
                case "stored":
                    storedMessages.remove(messageToDelete);
                    break;
                case "disregarded":
                    disregardedMessages.remove(messageToDelete);
                    break;
            }
            
            // Remove from hash and ID arrays
            messageHashes.remove(messageHash);
            messageIds.remove(messageToDelete.getMessageId());
            
            JOptionPane.showMessageDialog(null, 
                "Message successfully deleted from " + listType + " messages!\n" +
                "Hash: " + messageHash + "\n" +
                "Message: " + messageToDelete.getMessage());
        } else {
            JOptionPane.showMessageDialog(null, "No message found with hash: " + messageHash);
        }
    }
    
    // f. Display report with full details of all sent messages
    public void displaySentMessagesReport() {
        if (sentMessages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages to display.");
            return;
        }
        
        StringBuilder report = new StringBuilder("SENT MESSAGES REPORT\n\n");
        report.append("Total Sent Messages: ").append(sentMessages.size()).append("\n\n");
        
        for (Message msg : sentMessages) {
            report.append("Message Hash: ").append(msg.getMessageHash()).append("\n")
                  .append("Recipient: ").append(msg.getRecipient()).append("\n")
                  .append("Message: ").append(msg.getMessage()).append("\n")
                  .append("Message ID: ").append(msg.getMessageId()).append("\n")
                  .append("------------------------\n");
        }
        
        JOptionPane.showMessageDialog(null, report.toString());
    }
    
    // Method to populate with test data from P3 requirements
    public void populateWithTestData() {
        // Test Data Message 1 - Sent
        Message msg1 = new Message(1);
        msg1.setRecipient("+27834557896");
        msg1.setMessage("Did you get the cake?");
        msg1.setSent(true);
        msg1.setMessageHash("10:1:DIDCAKE");
        addMessage(msg1);
        
        // Test Data Message 2 - Stored
        Message msg2 = new Message(2);
        msg2.setRecipient("+27838884567");
        msg2.setMessage("Where are you? You are late! I have asked you to be on time.");
        msg2.setStored(true);
        msg2.setMessageHash("20:2:WHERETIME");
        addMessage(msg2);
        
        // Test Data Message 3 - Disregarded
        Message msg3 = new Message(3);
        msg3.setRecipient("+27834484567");
        msg3.setMessage("Yohoooo, I am at your gate.");
        // Not sent or stored = disregarded
        msg3.setMessageHash("30:3:YOHOOGATE");
        addMessage(msg3);
        
        // Test Data Message 4 - Sent
        Message msg4 = new Message(4);
        msg4.setRecipient("0838884567");
        msg4.setMessage("It is dinner time!");
        msg4.setSent(true);
        msg4.setMessageHash("40:4:ITTIME");
        addMessage(msg4);
        
        // Test Data Message 5 - Stored
        Message msg5 = new Message(5);
        msg5.setRecipient("+27838884567");
        msg5.setMessage("Ok, I am leaving without you.");
        msg5.setStored(true);
        msg5.setMessageHash("50:5:OKYOU");
        addMessage(msg5);
    }
}