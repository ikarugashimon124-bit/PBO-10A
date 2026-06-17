/* Nama File    : ReadSerializedPerson.java
 * Deskripsi    : Program untuk membaca objek Person yang terserialisasi
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

import java.io.*;

public class ReadSerializedPerson {

    public static void main(String[] args) {
        Person person = null;
        try {
            //membuka file input stream untuk membaca objek
            FileInputStream f = new FileInputStream("person.ser");
            ObjectInputStream s = new ObjectInputStream(f);
            person = (Person) s.readObject();           //membaca objek dari file
            s.close();
            System.out.println("serialized person name = " + person.getName());
        } catch (Exception ioe) {
            ioe.printStackTrace();
        }
    }
}
