package org.example.Library;

import java.io.IOException;

public interface FileManager {
    void saveToFile(String filename) throws IOException;
    void loadFromFile(String filename);
}
