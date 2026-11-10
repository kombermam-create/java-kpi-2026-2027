import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

// Окремий клас для роботи з файлами: збереження і читання набору фігур
public class ShapeFileStorage {

    public static void save(Shape[] shapes, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(shapes);
        }
    }

    public static Shape[] load(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Shape[]) in.readObject();
        }
    }
}
