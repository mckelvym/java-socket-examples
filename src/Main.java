import java.io.PrintStream;

/**
 * 
 */

/**
 * @author mark
 *
 */
public class Main {

	static final PrintStream cout = System.out;
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		cout.println("Starting up..");
		new UDPSocketServer();
		cout.println("Finishing.");
	}

}
