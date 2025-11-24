package com.mycompany.projecthibernate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

/**
 * Entidad Usuario que representa un registro dentro de la tabla 'usuario' 
 * en la base de datos. Incluye información personal básica.
 */
@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private String apellido;
    private String tipoDocumento;
    private String numeroDocumento;
    private String celular;
    private String ciudad;

    /**
     * Constructor vacío requerido por Hibernate.
     */
    public Usuario() {
    }

    /**
     * Constructor principal para crear objetos Usuario.
     */
    public Usuario(
            String nombre, 
            String apellido, 
            String tipoDocumento,
            String numeroDocumento, 
            String celular, 
            String ciudad) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.celular = celular;
        this.ciudad = ciudad;
    }

}
