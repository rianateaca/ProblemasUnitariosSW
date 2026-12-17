package problema1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {

    private Map <String, List<String>> words;               // utilizo Map para almacenar cada palabra con su definición (o varias definiciones)

    public DictionaryImpl(){
        words = new HashMap<>();
    }

    @Override
    public  void defineWord(String word, String definition){
       if (!words.containsKey(word)) {
           words.put(word, new ArrayList<>());                  // si la palabra no está en el diccionario añadirla, y con un arraylist vacío para ir añadiendo las diversas definiciones
       }                                                        // si la palabra está en el diccionario -> añadir definición (y si está añadir una nueva)
           words.get(word).add(definition);
   }

   @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (words.containsKey(word)){
            return words.get(word);
        } else {
            throw new NotDefinedException("La palabra introducida no se encuentra en el diccionario.");
        }
   }

}