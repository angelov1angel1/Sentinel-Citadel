package ch.angelov.sential;
import java.net.Socket;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.net.NetworkInterface;
import java.net.InetAddress;
import java.net.Inet4Address;
import java.util.Collections;
import java.io.IOException; 
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.File;

public class Sential {
    
    private static final String HOME = System.getProperty("user.home"); 
    private static final Path PORT_LIST = Path.of(HOME, ".sentinel", "ports_list.txt");

    public static void createFile() { 

        try 
        {
            if (Files.exists(PORT_LIST)) {
                IO.println("File *ports_list.txt* exist");
            } else {
                File newDirectory = new File(HOME, ".sentinel");
                if (newDirectory.exists()) {

                } else {
                    newDirectory.mkdir();
                }
                Files.createFile(PORT_LIST);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    } 

        
    public static void main(String[] args) { 
        
        int range = 65536;
        ArrayList<Integer> open_ports = new ArrayList<>();
        ArrayList<String> ip_list = new ArrayList<>();
        ip_list.add("localhost");
        String address;

        createFile();

        try {
            InetAddress myIP = Inet4Address.getLocalHost();
            address = myIP.getHostAddress();
        } catch(Exception e) {
                IO.println("Can't locate host IP-adress ");
                address = "0.0.0.0";
                return;
        }

        ip_list.add(address);
        
        for (String ip : ip_list) {
            for (int i = 1; i <= range; i++) {
                int port = i;  
                try {
                    Socket socket = new Socket(); // Gets a random socket to knock on others
                    socket.connect(new InetSocketAddress(ip, port), 200);
                    if (port != socket.getLocalPort()) { // making sure its not the socket taken by this tool
                        open_ports.add(port);
                    } 
                } catch(Exception e) {
                    
                }
            }
            IO.println(open_ports);
            open_ports.clear();
        }
        */
    }
}