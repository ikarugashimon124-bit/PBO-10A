/* Nama File    : MainDAO.java
 * Deskripsi    : Main program untuk akses DAO
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

public class MainDAO {

    public static void main(String args[]) {
        Person person = new Person("Indra");        //membuat objek person baru
        DAOManager m = new DAOManager();            //membuat objek DAOManager
        m.setPersonDAO(new MySQLPersonDAO());       //set implementasi DAO ke MySQL
        try {
            m.getPersonDAO().savePerson(person);    //simpan objek person ke database
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
