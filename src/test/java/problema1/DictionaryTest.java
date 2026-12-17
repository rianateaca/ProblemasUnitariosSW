package problema1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DictionaryTest {
    private Dictionary dictionary;

    @BeforeEach
    void setUp(){
        dictionary = new DictionaryImpl();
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
        List<String> definitions_banco = dictionary.getDefinitions("Banco");
        List<String> definitions_cabra = dictionary.getDefinitions("Cabra");
        List<String> definitions_empanada = dictionary.getDefinitions("Empanada");
        assertTrue(definitions_banco.contains("Asiento"));
        assertTrue(definitions_cabra.contains("Animal"));
        assertTrue(definitions_empanada.contains("Comida"));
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
        assertThrows(NotDefinedException.class, () -> {                     // Conseguir la definición de una palabra que no está en el diccionario
            dictionary.getDefinitions("Banco");
        });
    }
}

