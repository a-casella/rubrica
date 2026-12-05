package it.rubrica.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class per il caricamento di configurazioni.
 */
public class ConfigLoader {

    /**
     * Carica le proprietà da un file specificato nel filesystem.
     * 
     * @param fileName il nome del file da caricare
     * @return un oggetto Properties contenente le configurazioni
     * @throws Exception se il file non è presente o non può essere letto
     */
    public static Properties loadProperties(String fileName) throws Exception {
        File configFile = new File(fileName);
        if (!configFile.exists()) {
            throw new Exception("Errore: File di configurazione '" + fileName + "' non trovato nella cartella corrente.");
        }

        Properties props = new Properties();
        try (InputStream is = new FileInputStream(configFile)) {
            props.load(is);
        }
        return props;
    }
}
