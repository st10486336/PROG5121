package poe_p1;

/**
 * @author RC_Student_lab
 */
import javax.swing.JOptionPane;

public class Validator {
    private String firstName;
    private String lastName;
    private String registeredUsername;
    private String registeredPassword;
    private String loginUserName;
    private String cellPhoneNumber;
    private MessageStore messageStore = new MessageStore(); //ADDED FOR P3

    public boolean checkUserName(String username) {
        if (username == null) return false;
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null) return false;
        if (password.length() < 8) return false;
        
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = !password.matches("[A-Za-z0-9]*");
        
        return hasUppercase && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cellphone) {
        if (cellphone == null) return false;
        return cellphone.matches("^(\\+27|27)[0-9]{9}$");
    }

    public String registerUser() {
        // added while loops for p2
        while (true) {
            firstName = JOptionPane.showInputDialog(null, "Enter your first name:");
            if (firstName == null) return "Registration cancelled.";
            
            lastName = JOptionPane.showInputDialog(null, "Enter your last name:");
            if (lastName == null) return "Registration cancelled.";
            
            registeredUsername = JOptionPane.showInputDialog(null,
                "Create a username:\n- Must contain an underscore\n- No more than 5 characters");
            if (registeredUsername == null) return "Registration cancelled.";
            
            if (!checkUserName(registeredUsername)) {
                JOptionPane.showMessageDialog(null, 
                    "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
                continue; // Retry registration
            }

            String password = JOptionPane.showInputDialog(null,
                "Create a password:\n- At least 8 characters\n- Contains capital letter\n- Contains number\n- Contains special character");
            if (password == null) return "Registration cancelled.";
            
            if (!checkPasswordComplexity(password)) {
                JOptionPane.showMessageDialog(null, 
                    "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
                continue; // Retry registration
            }
            registeredPassword = password;

            cellPhoneNumber = JOptionPane.showInputDialog(null,
                "Enter your cell phone number (+27 format):");
            if (cellPhoneNumber == null) return "Registration cancelled.";
            
            if (!checkCellPhoneNumber(cellPhoneNumber)) {
                JOptionPane.showMessageDialog(null, 
                    "Cell phone number incorrectly formatted or does not contain international code.");
                continue; // Retry registration
            }

            return "User registered successfully";
        }
    }

    public boolean loginUser() {
        loginUserName = JOptionPane.showInputDialog(null, "Enter your username:");
        String loginPassword = JOptionPane.showInputDialog(null, "Enter your password:");
        
        if (registeredUsername == null || registeredPassword == null) {
            return false;
        }
        return loginUserName != null && loginPassword != null && 
               loginUserName.equals(registeredUsername) && 
               loginPassword.equals(registeredPassword);
    }

    public String returnLoginStatus() {
        if (loginUser()) {
            // messaging will only stat when login is successful
            startMessagingApplication();
            return "Welcome " + firstName + "," + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
//messaging program starts
    
    private void startMessagingApplication() {
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        
        boolean running = true;
        
        while (running) {
            String[] options = {"Send Messages", "Show recently sent messages", "Task Reports", "Quit"}; // === MODIFIED FOR P3 ===
            int choice = JOptionPane.showOptionDialog(null,
                "Choose an option:",
                "QuickChat Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
            
            switch (choice) {
                case 0: // Send Messages
                    sendMessagesFlow();
                    break;
                case 1: // Show recently sent messages
                    JOptionPane.showMessageDialog(null, "Coming Soon.");
                    break;
                case 2: // Task Reports - NEW OPTION FOR P3
                    showTaskReportsMenu();
                    break;
                case 3: // Quit
                case JOptionPane.CLOSED_OPTION:
                    running = false;
                    JOptionPane.showMessageDialog(null, "Thank you for using QuickChat. Goodbye!");
                    break;
            }
        }
    }

    private void sendMessagesFlow() {
        try {
            String numMessagesStr = JOptionPane.showInputDialog(null, 
                "How many messages would you like to send?");
            
            if (numMessagesStr == null) return; // User cancelled
            
            int numMessages = Integer.parseInt(numMessagesStr);
            
            for (int i = 1; i <= numMessages; i++) {
                Message message = new Message(i);
                
                // Get recipient
                String recipient = JOptionPane.showInputDialog(null, 
                    "Enter recipient cell phone number (e.g., +27838968976):");
                
                if (recipient == null) continue; // User cancelled
                
                int recipientCheck = message.checkRecipientCell(recipient);
                if (recipientCheck == -1) {
                    JOptionPane.showMessageDialog(null, 
                        "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
                    i--; // Retry this message
                    continue;
                }
                
                // message content
                String messageContent = JOptionPane.showInputDialog(null, 
                    "Enter your message (max 250 characters):");
                
                if (messageContent == null) continue; // User cancelled
                
                // message length
                if (messageContent.length() > 250) {
                    JOptionPane.showMessageDialog(null, 
                        "Please enter a message of less than 250 characters.");
                    i--; // Retry this message
                    continue;
                }
                
                message.setMessage(messageContent);
                
                // message hash
                message.createMessageHash();
                
                // Show message action options
                String actionResult = message.sentMessage();
                JOptionPane.showMessageDialog(null, actionResult);
                
                // === ADDED FOR P3 ===
                messageStore.addMessage(message); // Store message in arrays
                
                // shows if message was sent or stored
                if (actionResult.contains("sent") || actionResult.contains("stored")) {
                    String messageDetails = message.printMessages();
                    JOptionPane.showMessageDialog(null, 
                        "Message Details:\n" + messageDetails);
                    
                    // Store message
                    if (actionResult.contains("stored")) {
                        String json = message.storeMessage();
                        JOptionPane.showMessageDialog(null, 
                            "Message stored as JSON:\n" + json);
                    }
                }
            }
            
            // Shows total messages that the user sent
            JOptionPane.showMessageDialog(null, 
                "Total messages sent in this session: " + Message.getTotalSentMessages());
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Please enter a valid number for messages.");
        }
    }

    // === ADD THIS NEW METHOD FOR P3 ===
    private void showTaskReportsMenu() {
        String[] reportOptions = {
            "Display Sent Messages (Senders & Recipients)",
            "Display Longest Sent Message", 
            "Search Message by ID",
            "Search Messages by Recipient",
            "Delete Message by Hash",
            "Display Full Sent Messages Report",
            "Back to Main Menu"
        };
        
        boolean inReportMenu = true;
        
        while (inReportMenu) {
            int choice = JOptionPane.showOptionDialog(null,
                "Choose a report option:",
                "Task Reports Menu",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                reportOptions,
                reportOptions[0]);
            
            switch (choice) {
                case 0: // Display Sent Messages
                    messageStore.displaySentMessagesSendersAndRecipients();
                    break;
                case 1: // Display Longest Message
                    messageStore.displayLongestSentMessage();
                    break;
                case 2: // Search by ID
                    String searchId = JOptionPane.showInputDialog(null, "Enter Message ID to search:");
                    if (searchId != null && !searchId.trim().isEmpty()) {
                        messageStore.searchMessageById(searchId.trim());
                    }
                    break;
                case 3: // Search by Recipient
                    String recipient = JOptionPane.showInputDialog(null, "Enter recipient phone number:");
                    if (recipient != null && !recipient.trim().isEmpty()) {
                        messageStore.searchMessagesByRecipient(recipient.trim());
                    }
                    break;
                case 4: // Delete by Hash
                    String hash = JOptionPane.showInputDialog(null, "Enter message hash to delete:");
                    if (hash != null && !hash.trim().isEmpty()) {
                        messageStore.deleteMessageByHash(hash.trim());
                    }
                    break;
                case 5: // Display Full Report
                    messageStore.displaySentMessagesReport();
                    break;
                case 6: // Back to main menu
                case JOptionPane.CLOSED_OPTION:
                    inReportMenu = false;
                    break;
            }
        }
    }
}