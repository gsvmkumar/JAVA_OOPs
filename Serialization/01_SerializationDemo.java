/*
Theory: Serialization converts an object into bytes and back.
Why it exists: to persist or transfer object state.
Real-world example: saving an employee profile snapshot.
Expected output:
Serialized employee bytes: <length>
Deserialized employee name: Anil
Transient password after deserialization: null
Memory explanation: live heap state is written into a stream; deserialization reconstructs a new heap object.
Common mistake: serializing sensitive data without transient.
Best practice: use serialVersionUID and avoid unnecessary serialization.
Interview questions: Why is transient used?
*/
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class SerializableEmployee implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private transient String password;

    SerializableEmployee(String name, String password) {
        this.name = name;
        this.password = password;
    }

    String getName() {
        return name;
    }

    String getPassword() {
        return password;
    }
}

class SerializationDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        SerializableEmployee employee = new SerializableEmployee("Anil", "secret123");

        ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
        try (ObjectOutputStream outputStream = new ObjectOutputStream(byteStream)) {
            outputStream.writeObject(employee);
        }

        byte[] bytes = byteStream.toByteArray();
        System.out.println("Serialized employee bytes: " + bytes.length);

        SerializableEmployee restored;
        try (ObjectInputStream inputStream = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            restored = (SerializableEmployee) inputStream.readObject();
        }

        System.out.println("Deserialized employee name: " + restored.getName());
        System.out.println("Transient password after deserialization: " + restored.getPassword());
    }
}