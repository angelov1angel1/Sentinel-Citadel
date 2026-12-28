package ch.angelov.sential;
import java.net.Socket;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.net.NetworkInterface;
import java.net.InetAddress;
import java.net.Inet4Address;
import java.util.Collections;

public class Sential {
    public static void main(String[] args) { 
        try {
            InetAddress myIP = InetAddress.getLocalHost();
            System.out.println(myIP.getHostAddress());
        } catch(Exception e) {
                IO.println("something is wrong mate")
        }


        /*
        int range = 65536;
        String[] ip = {"localhost", "0.0.0.0"};
        for (String p : ip) {
            ArrayList<Integer> open_ports = new ArrayList<>();
            for (int i = 1; i <= range; i++) {
                int port = i;  
                try {
                    Socket socket = new Socket(); // Gets a random socket to knock on others
                    socket.connect(new InetSocketAddress(p, port), 200);
                    if (port != socket.getLocalPort()) { // making sure its not the socket taken by this tool
                        open_ports.add(port);
                    } 
                } catch(Exception e) {
                
                }
            }
            IO.println(open_ports);
        }
        */
    }
}