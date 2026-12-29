package ch.angelov.sentinel;
import java.util.ArrayList;

public class Sentinel {

    public static void main(String[] args) { 
        
        ArrayList<String> ip_list = new ArrayList<>();
        String address = PortScanner.getIp();
        if (address == null) {
            return;
        }
        ip_list.add(address);
        ip_list.add("localhost");

        if (!Baseline.checkFile()) {
            Baseline.createFile();
        }

        ArrayList<AddressPort> open_ports = PortScanner.scan(ip_list);
        ArrayList<AddressPort> file_ports = Baseline.load();
        if (file_ports == null) {
            return;
        }

        IO.println(open_ports);
        IO.println(file_ports);       
        
        if (file_ports.isEmpty()) {
            Baseline.save(open_ports);
        } else {
            for (AddressPort p : open_ports) {
                if (!file_ports.contains(p)) {
                    IO.println("New Port: " + p);
                }
            }
        }
    }
}
