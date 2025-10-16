
package kivetelek;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileIO {
    public void fajlMuvelet() throws IOException{
        Files.readString(Path.of("nincsMeg.txt"));
        
    }
}
