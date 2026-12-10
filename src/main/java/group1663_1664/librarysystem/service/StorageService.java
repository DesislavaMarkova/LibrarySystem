package group1663_1664.librarysystem.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class StorageService {
    private static final String FILE_NAME = "library_data.dat";

    public void save(LibraryData data) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public LibraryData load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (LibraryData) in.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}