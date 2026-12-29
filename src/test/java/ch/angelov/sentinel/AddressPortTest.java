package ch.angelov.sentinel; 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList; 

public class AddressPortTest {

    @Test
    public void ReadFile() {
        AddressPort st = new AddressPort("localhost:2567");
        AddressPort norm = new AddressPort("localhost", 2567);
        assertEquals("localhost", st.getAddress());
        assertEquals(2567, st.getPort());
        assertEquals(st, norm);
    }

    @Test
    public void SamePort() {
        AddressPort test = new AddressPort("localhost", 243);
        AddressPort test1 = new AddressPort("localhost", 243);
        ArrayList<AddressPort> file_ports = new ArrayList<>();
        file_ports.add(test1); 
        assertEquals(true, file_ports.contains(test));
    }

    @Test
    public void DiffrentPort() {
        AddressPort test = new AddressPort("localhost", 243);
        AddressPort test1 = new AddressPort("localhost", 242);
        ArrayList<AddressPort> file_ports = new ArrayList<>();
        file_ports.add(test1); 
        assertEquals(false, file_ports.contains(test));
    }

    @Test
    public void DiffrentAddress() {
        AddressPort test = new AddressPort("localhost", 243);
        AddressPort test1 = new AddressPort("network", 243);
        ArrayList<AddressPort> file_ports = new ArrayList<>();
        file_ports.add(test1); 
        assertEquals(false, file_ports.contains(test));
    }
    

}