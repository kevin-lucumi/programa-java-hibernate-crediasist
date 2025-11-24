package com.mycompany.projecthibernate;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Clase de utilidad para inicializar y obtener la SessionFactory de Hibernate.
 * SessionFactory administra las sesiones y la conexión al motor de base de datos.
 */
public class HibernateUtil {

    // Se crea una sola instancia para toda la aplicación (Patrón Singleton)
    private static final SessionFactory sessionFactory = buildSessionFactory();

    /**
     * Construye la SessionFactory cargando la configuración desde hibernate.cfg.xml.
     */
    private static SessionFactory buildSessionFactory() {
        try {
            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            return new MetadataSources(registry)
                    .addAnnotatedClass(Usuario.class)
                    .buildMetadata()
                    .buildSessionFactory();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error construyendo SessionFactory: " + e.getMessage());
        }
    }

    /**
     * Devuelve la instancia única de SessionFactory.
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
