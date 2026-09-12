import nl.jqno.equalsverifier.EqualsVerifier;
import org.junit.jupiter.api.Test;

class PersonTest {

    @Test
    void testEqualsContract() {
        EqualsVerifier.forClass(Person.class)
                .usingGetClass()
                .verify();
    }
}