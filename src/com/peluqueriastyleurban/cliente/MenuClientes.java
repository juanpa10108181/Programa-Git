package com.peluqueriastyleurban.cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MenuClientes {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ClienteDAO clienteDAO = new ClienteDAO();
        int opcion;

        do {
            System.out.println("\n--- MENU CLIENTES - PELUQUERIA STYLE URBAN ---");
            System.out.println("1. Insertar cliente");
            System.out.println("2. Consultar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = teclado.nextLine();
                    System.out.print("Telefono: ");
                    String telefono = teclado.nextLine();
                    System.out.print("Correo: ");
                    String correo = teclado.nextLine();
                    System.out.print("Direccion: ");
                    String direccion = teclado.nextLine();

                    Cliente nuevoCliente = new Cliente();
                    nuevoCliente.setNombre(nombre);
                    nuevoCliente.setApellido(apellido);
                    nuevoCliente.setTelefono(telefono);
                    nuevoCliente.setCorreo(correo);
                    nuevoCliente.setDireccion(direccion);

                    try {
                        clienteDAO.insertarCliente(nuevoCliente);
                        System.out.println("Cliente insertado correctamente.");
                    } catch (SQLException e) {
                        System.out.println("Error al insertar: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        List<Cliente> clientes = clienteDAO.consultarClientes();
                        if (clientes.isEmpty()) {
                            System.out.println("No hay clientes registrados.");
                        } else {
                            for (Cliente c : clientes) {
                                System.out.println(c);
                            }
                        }
                    } catch (SQLException e) {
                        System.out.println("Error al consultar: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.print("ID del cliente a actualizar: ");
                    int idActualizar = Integer.parseInt(teclado.nextLine());

                    System.out.print("Nuevo nombre: ");
                    String nombreNuevo = teclado.nextLine();
                    System.out.print("Nuevo apellido: ");
                    String apellidoNuevo = teclado.nextLine();
                    System.out.print("Nuevo telefono: ");
                    String telefonoNuevo = teclado.nextLine();
                    System.out.print("Nuevo correo: ");
                    String correoNuevo = teclado.nextLine();
                    System.out.print("Nueva direccion: ");
                    String direccionNueva = teclado.nextLine();

                    Cliente clienteActualizado = new Cliente();
                    clienteActualizado.setIdCliente(idActualizar);
                    clienteActualizado.setNombre(nombreNuevo);
                    clienteActualizado.setApellido(apellidoNuevo);
                    clienteActualizado.setTelefono(telefonoNuevo);
                    clienteActualizado.setCorreo(correoNuevo);
                    clienteActualizado.setDireccion(direccionNueva);

                    try {
                        clienteDAO.actualizarCliente(clienteActualizado);
                        System.out.println("Cliente actualizado correctamente.");
                    } catch (SQLException e) {
                        System.out.println("Error al actualizar: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("ID del cliente a eliminar: ");
                    int idEliminar = Integer.parseInt(teclado.nextLine());

                    try {
                        clienteDAO.eliminarCliente(idEliminar);
                        System.out.println("Cliente eliminado correctamente.");
                    } catch (SQLException e) {
                        System.out.println("Error al eliminar: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);

        teclado.close();
    }
}