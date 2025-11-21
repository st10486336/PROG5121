package poe_p1;

import javax.swing.JOptionPane;

/**
 * @author RC_Student_lab
 */
public class Poe_P1 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Validator validator = new Validator();

        String registrationResult = validator.registerUser();
        if (registrationResult != null) {
            JOptionPane.showMessageDialog(null, registrationResult);
        }
       
        // for login and messaging
        String loginStatus = validator.returnLoginStatus();
        JOptionPane.showMessageDialog(null, loginStatus);
    }
}