package com.mycompany.projecthibernate;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Clase principal. Inserta un Usuario en la base de datos utilizando Hibernate.
 */
public class ProjectHibernate {

    public static void main(String[] args) {

        // Se abre la sesión para comunicarse con la BD
        Session session = HibernateUtil.getSessionFactory().openSession();

        // Se inicia una transacción
        Transaction tx = session.beginTransaction();

        // Se crea un nuevo usuario con datos completos
        Usuario u = new Usuario(
                "Kevin",
                "Lucumi",
                "CC",
                "1090123456",
                "3115678901",
                "Cali"
        );

        // Guardar el usuario en la BD
        session.persist(u);

        // Confirmar los cambios
        tx.commit();

        // Cerrar sesión
        session.close();

        System.out.println("Usuario guardado correctamente con todos los datos.");
    }
}
