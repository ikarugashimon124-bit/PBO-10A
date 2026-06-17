/* Nama File    : MySQLPersonDAO.java
 * Deskripsi    : implementasi PersonDAO untuk MySQL
 * Pembuat      : Mutiara Ayu Pramono - 24060123140131
 * Tanggal      : 17 Juni 2026
 */

import java.sql.*;

public class MySQLPersonDAO implements PersonDAO {

    //menyimpan objek person ke dalam database MySQL
    public void savePerson(Person person) throws Exception {
        String name = person.getName();
        //membuat koneksi, nama db, user, password menyesuaikan
        //untuk MySQL 8+, ganti driver dan tambahkan ?useSSL=false&serverTimezone=UTC
       
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost/pbo?useSSL=false&serverTimezone=UTC",
                "root", "");
        
        //kerjakan mysql query
        String query = "INSERT INTO person(name) VALUES('" + name + "')";
        System.out.println(query);
        Statement s = con.createStatement();
        s.executeUpdate(query);
        //tutup koneksi database
        con.close();
    }
}
