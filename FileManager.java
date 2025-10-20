import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "Pelicula_libros.csv";

    public static Node loadTree() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Node) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }

    public static void saveTree(Node root) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}