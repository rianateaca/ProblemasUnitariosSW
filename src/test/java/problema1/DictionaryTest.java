package problema1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class DictionaryTest {
    private Dictionary dictionary;

    @BeforeEach
    void setUp(){
        Dictionary dictionary = new DictionaryImpl();
    }

    @Test
    void testdefineWord_addOneNewWord() throws NotDefinedException {
        dictionary.defineWord("Banco","Asiento");               // añadir nueva palabra
        List <String> definition = dictionary.getDefinitions("Banco");
        assertEquals(1, definition.size());
        assertTrue(definition.contains("Asiento"));
    }

    @Test
    void testdefineWord_addMultipleNewWords() throws NotDefinedException {
        dictionary.defineWord("Banco","Asiento");               // añadir varias nuevas palabra
        dictionary.defineWord("Cabra","Animal");
        dictionary.defineWord("Empanada","Comida");
        assertEquals("Asiento", dictionary.getDefinitions("Banco"));
        assertEquals("Animal", dictionary.getDefinitions("Cabra"));
        assertEquals("Comida", dictionary.getDefinitions("Empanada"));
    }

    @Test
    void testdefineWord_addAWordAndMultipleDefinition() throws NotDefinedException {
        dictionary.defineWord("Banco","Asiento");               // añadir nueva palabra con multiples definiciones
        dictionary.defineWord("Banco","Entidad Financiera");
        dictionary.defineWord("Banco","Conjunto");
        List <String> definitions = dictionary.getDefinitions("Banco");
        assertEquals(3,definitions.size());
        assertTrue(definitions.contains("Asiento"));
        assertTrue(definitions.contains("Entidad Financiera"));
        assertTrue(definitions.contains("Conjunto"));
    }

    @Test
    void testGetDefinitions_addDefinitionToAWordIsNotInTheDicctionary() {
        assertThrows(NotDefinedException.class, () -> {
            dictionary.getDefinitions("Banco");
        });
    }
}

