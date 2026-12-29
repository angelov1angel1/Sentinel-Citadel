package ch.angelov.sentinel;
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
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.List;

public class Sentinel {
    private static final String HOME = System.getProperty("user.home"); 
    private static final Path PORT_LIST = Path.of(HOME, ".sentinel", "ports_list.txt");
    // Improvements after it works: Make a boolean method that checks the existence and if false call a void tha only creates 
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
        //ArrayList<Integer> open_ports = new ArrayList<>();
        ArrayList<AddressPort> open_ports = new ArrayList<>();
        ArrayList<AddressPort> file_ports = new ArrayList<>();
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
                try (Socket socket = new Socket()) { // Gets a random socket to knock on others
                    socket.connect(new InetSocketAddress(ip, port), 200);
                    if (port != socket.getLocalPort()) { // making sure its not the socket taken by this tool
                        
                        if (ip.equals("localhost")) {
                            open_ports.add(new AddressPort("localhost", port));
                        } else {
                            open_ports.add(new AddressPort("network", port));
                        }
                        
                        
                    } 
                } catch(Exception e) {
                    
                }
            }
        }

        try {
            List<String> from_file = Files.readAllLines(PORT_LIST);
            for (int i = 0; i < from_file.size(); i++) {
                String p = from_file.get(i);
                file_ports.add(new AddressPort(p));
            }
        } catch(IOException e) {
            e.printStackTrace();
            return;
        }

        IO.println(open_ports);
        IO.println(file_ports);       
        
        try {
            if (file_ports.isEmpty()) {
                FileWriter fw = new FileWriter(PORT_LIST.toFile(), true);
                BufferedWriter bw = new BufferedWriter(fw);
                for (AddressPort p : open_ports) {
                    bw.write(p.toString());
                    bw.newLine();
                }
                bw.close();
            } else {
                for (AddressPort p : open_ports) {
                    if (!file_ports.contains(p)) {
                        IO.println("New Port: " + p);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
            
    }
}