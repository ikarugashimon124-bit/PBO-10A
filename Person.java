/* Nama File    : Person.java
 * Deskripsi    : Person database model dan serializable object
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

import java.io.Serializable;

public class Person implements Serializable {

    /******************ATRIBUT*****************/
    private int id;
    private String name;

    /******************METHOD******************/
    //konstruktor untuk membuat person dengan nama
    public Person(String n) {
        name = n;
    }

    //konstruktor untuk membuat person dengan id dan nama
    public Person(int i, String n) {
        id = i;
        name = n;
    }

    //mengembalikan nilai id
    public int getId() {
        return id;
    }

    //mengembalikan nilai name
    public String getName() {
        return name;
    }
}
