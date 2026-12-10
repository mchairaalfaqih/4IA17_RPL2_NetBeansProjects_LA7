/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MahasiswaDAO;

import config.HibernateUtil;
import model.ModelMahasiswa;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class MahasiswaDAO {

    public void simpan(ModelMahasiswa mahasiswa) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(mahasiswa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public List<ModelMahasiswa> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM ModelMahasiswa", ModelMahasiswa.class).list();
        }
    }
}