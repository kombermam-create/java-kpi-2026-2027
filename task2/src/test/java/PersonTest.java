import com.google.gson.Gson;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonTest {

    @Test
    void equalafterjsonserializatioon() {
        Person original = new Person("Ivanenko", "Ivan", 20);
        
        System.out.println("Original Person:");
        System.out.println(original);

        Gson gson = new Gson();

        String json = gson.toJson(original);

        Person restored = gson.fromJson(json, Person.class);

        System.out.println("Restored Person:");
        System.out.println(restored);

        assertEquals(original, restored);
    }
}