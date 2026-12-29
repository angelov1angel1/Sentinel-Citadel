package ch.angelov.sentinel;
import java.util.Objects;

public class AddressPort {
    private final String address;
    private final int port;

    AddressPort(String address, int port) {
        this.address = address;
        this.port = port;
    }

    AddressPort(String text) {
        String[] s = text.split(":");
        this.address = s[0];
        this.port = Integer.parseInt(s[1]);
    }

    public String getAddress() {
        return address;
    }

    public int getPort() {
        return port;
    }

    public String toString() {
        return address + ":" + port;
    }

    public boolean equals(Object other) {
        if (other instanceof AddressPort o) {
            return address.equals(o.getAddress()) && port == o.getPort();
        }
        return false;
    }
    // no use 
    public int hashCode() {
        return Objects.hash(address, port);
    }
}
    