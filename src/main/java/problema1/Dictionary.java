package problema1;

import problema1.NotDefinedException;

import java.util.Collection;
import java.util.List;

interface Dictionary {
    void defineWord(String word, String definition);            // añade una palabra nueva o la definición de una ya existente
    List<String> getDefinitions(String word)                    // devuelve definición de una palabra
        throws NotDefinedException;                                 // si la palabra no existe se lanza excepción
}


