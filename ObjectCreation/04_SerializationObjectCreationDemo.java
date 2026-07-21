import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class SerializableTicket implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String ticketId;

    SerializableTicket(String ticketId) {
        this.ticketId = ticketId;
    }
}

class SerializationObjectCreationDemo {
    public static void main(String[] args) throws Exception {
        SerializableTicket ticket = new SerializableTicket("T-1");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(out);
        oos.writeObject(ticket);
        oos.close();

        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(out.toByteArray()));
        SerializableTicket restored = (SerializableTicket) ois.readObject();
        System.out.println(restored.getClass().getSimpleName());
    }
}