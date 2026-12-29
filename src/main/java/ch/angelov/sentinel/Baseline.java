package ch.angelov.sentinel;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.nio.file.Path;
import java.nio.file.Files;

public class Baseline {
    private static final String HOME = System.getProperty("user.home"); 
    private static final Path PORT_LIST = Path.of(HOME, ".sentinel", "ports_list.txt");

    public static void createFile() { 
        try 
        {
            File newDirectory = new File(HOME, ".sentinel");
            if (newDirectory.exists()) {
            } else {
                newDirectory.mkdir();
            }
            Files.createFile(PORT_LIST);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    } 

    public static boolean checkFile() {
        return Files.exists(PORT_LIST);
    }

    public static ArrayList<AddressPort> load() {
        ArrayList<AddressPort> file_ports = new ArrayList<>();
        try {
            List<String> from_file = Files.readAllLines(PORT_LIST);
            for (int i = 0; i < from_file.size(); i++) {
                String p = from_file.get(i);
                file_ports.add(new AddressPort(p));
            }
        } catch(IOException e) {
            e.printStackTrace();
            return null;
        }
        return file_ports;
    }

    public static void save(ArrayList<AddressPort> open_ports) {
        try {
            FileWriter fw = new FileWriter(PORT_LIST.toFile(), true);
            BufferedWriter bw = new BufferedWriter(fw);
            for (AddressPort p : open_ports) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.close();
            IO.println("Baseline saved");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}