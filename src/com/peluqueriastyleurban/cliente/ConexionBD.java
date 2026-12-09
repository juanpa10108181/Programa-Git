package com.peluqueriastyleurban.cliente;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL_BASE_DATOS = "jdbc:mysql://localhost:3306/peluqueria_style_urban?useSSL=false&serverTimezone=America/Bogota";
    private static final String USUARIO_BASE_DATOS = "root";
    private static final String CLAVE_BASE_DATOS = "Xbox81360*";

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BASE_DATOS, USUARIO_BASE_DATOS, CLAVE_BASE_DATOS);
    }
}