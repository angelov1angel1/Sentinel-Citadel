package ch.angelov.sentinel;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;

public class PortScanner {
    public static String getIp() {
        String address;
        try {
            InetAddress myIP = Inet4Address.getLocalHost();
            address = myIP.getHostAddress();
            return address;
        } catch (Exception e) {
            IO.println("Can't locate host IP-adress ");
            return null;
        }
    }

    public static ArrayList<AddressPort> scan(ArrayList<String> ip_list) {
        int range = 65535;
        ArrayList<AddressPort> open_ports = new ArrayList<>();

        for (String ip : ip_list) {
            for (int i = 1; i <= range; i++) {
                int port = i;
                // Only checks if the port is open, no data is sent
                // nosemgrep: java.lang.security.audit.crypto.unencrypted-socket.unencrypted-socket
                try (Socket socket = new Socket()) { // Gets a random socket to knock on others
                    socket.connect(new InetSocketAddress(ip, port), 200);
                    if (port != socket.getLocalPort()) { // making sure its not the socket taken by
                                                         // this tool

                        if (ip.equals("localhost")) {
                            open_ports.add(new AddressPort("localhost", port));
                        } else {
                            open_ports.add(new AddressPort("network", port));
                        }
                    }
                } catch (IOException e) {
                    // port is closed
                }
            }
        }
        return open_ports;
    }
}
