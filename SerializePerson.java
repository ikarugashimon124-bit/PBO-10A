/* Nama File    : SerializePerson.java
 * Deskripsi    : Program untuk serialisasi objek Person ke dalam file
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

import java.io.*;

public class SerializePerson {

    public static void main(String[] args) {
        Person person = new Person("Panji");            //membuat objek person baru
        try {
            //membuka file output stream untuk menyimpan objek
            FileOutputStream f = new FileOutputStream("person.ser");
            ObjectOutputStream s = new ObjectOutputStream(f);
            s.writeObject(person);                      //menulis objek ke dalam file
            System.out.println("selesai menulis objek person");
            s.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
