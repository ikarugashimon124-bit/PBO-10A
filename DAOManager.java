/* Nama File    : DAOManager.java
 * Deskripsi    : pengelola DAO dalam program
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

public class DAOManager {

    /******************ATRIBUT*****************/
    private PersonDAO personDAO;

    /******************METHOD******************/
    //mengeset personDAO dengan implementasi yang diberikan
    public void setPersonDAO(PersonDAO person) {
        personDAO = person;
    }

    //mengembalikan personDAO yang aktif
    public PersonDAO getPersonDAO() {
        return personDAO;
    }
}
