package org.example;

import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = 0;
        double salario = 0;
        boolean salarioValido = false;
        boolean idValido = false;

        String update = "UPDATE EMPLEADO SET SALARIO = ? WHERE ID = ?";

        try (Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword());
             PreparedStatement ps = conn.prepareStatement(update)) {
            System.out.println("Conexión establecida con Oracle.");

            do {
                try {
                    System.out.println("Ingrese el ID del empleado:");
                    id = sc.nextInt();
                    sc.nextLine();
                    // BUSCO AL EMPLEADO CON EL ID INTRODUCIDO
                    PreparedStatement ps2 = conn.prepareStatement("SELECT * FROM EMPLEADO WHERE ID = ?");
                    ps2.setInt(1, id);
                    ResultSet rs = ps2.executeQuery();
                    if (rs.next()) {
                        idValido = true;
                        do {
                            try {
                                System.out.println("Escriba el nuevo salario del empleado");
                                salario = sc.nextDouble();
                                sc.nextLine();
                                if (salario <= 0) {
                                    System.out.println("El salario no puede ser negativo.");
                                } else {
                                    salarioValido = true;
                                }
                            }catch (InputMismatchException e2){
                                System.out.println("El salario ha de ser numérico.");
                                sc.nextLine();
                            }
                        }while (!salarioValido);
                    } else {
                        System.out.println("No se encontro el ID del empleado");
                    }
                }catch (InputMismatchException e){
                    System.out.println("El valor ha de ser numérico.");
                    sc.nextLine();
                }
            }while (!idValido);

            ps.setInt(2, id);
            ps.setDouble(1, salario);
            ps.executeUpdate();
            ps.close();
            System.out.println("Salario actualizado.");


        } catch (SQLException e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
    }
}