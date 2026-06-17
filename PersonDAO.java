/* Nama File    : PersonDAO.java
 * Deskripsi    : interface untuk person access object
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

public interface PersonDAO {

    //menyimpan objek person ke database
    public void savePerson(Person p) throws Exception;
}
