import javax.swing.JOptionPane;

public class JOptionONE {
    
    public static void main(String[] args) {
    	
    	while (true) {
    	
	String name = JOptionPane.showInputDialog(null, "Pogi ba si Jolo?", "Oo or Hindi", JOptionPane.QUESTION_MESSAGE);
    	
    	String message;
    	if (name == oo) {
    		message = "Yown thank you beri much!";
    		break;
		} else {
			exitProgram();
		}
			}
    	
    	else if (yesorno.trim().isEmpty())
    	{
    		JOptionPane.showInputDialog(null, "Oo o Hindi lang hindi pa masagot!", "Error", JOptionPane.ERROR_MESSAGE);
    		
			else {
    		exit.program();
			}
    	} 
    		private static void exitProgram() {
    		JOptionPane.showMessageDialog(null, "Goodbye!", "Exit", JOptionPane.INFORMATION_MESSAGE);
    		System.exit(0);
    	}
