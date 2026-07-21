import java.io.ByteArrayInputStream;

class TryWithResourcesDemo {
    public static void main(String[] args) throws Exception {
        try (ByteArrayInputStream input = new ByteArrayInputStream(new byte[] { 1, 2, 3 })) {
            System.out.println(input.read());
        }
    }
}