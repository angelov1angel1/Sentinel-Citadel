import java.net.Socket;
import java.net.InetSocketAddress;

public class Sential {
    
    int port = 80; 
    public void main() {
        
        for (int i = 1; i <= 1000; i++) {
            port = i;
            try {
                Socket socket = new Socket();
                socket.connect(new InetSocketAddress("localhost", port), 200);
                IO.print("It's open");
            } catch(Exception e) {
                IO.print("It's not open");
            }
        }
        
    }
}