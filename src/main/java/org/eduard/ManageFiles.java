package org.eduard;

import java.io.*;
import java.util.ArrayList;

public class ManageFiles
{
    public static <T> void saveInFile(ArrayList<T> tList, String fileName)
    {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName) ) )
        {
            oos.writeObject(tList);
            System.out.println("Information has been saved with success"+ fileName);
        }
        catch (IOException e) { System.err.println("Error at saving in file"+ e.getMessage() ); }
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> readFromFile(String fileName)
    {
        ArrayList<T> tArrayList = new ArrayList<>();

        File file = new File(fileName);

        if (!file.exists() )
        {
            System.out.println("File "+ fileName +" does not exist yet");
            return tArrayList;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName) ) )
        {
            tArrayList =  (ArrayList<T>) ois.readObject();
            System.out.println("File "+ fileName +" does not exist yet");
        }
        catch (IOException | ClassNotFoundException e) { System.err.println("Error at reading from file"+ e.getMessage() ); }

        return tArrayList;
    }
}
