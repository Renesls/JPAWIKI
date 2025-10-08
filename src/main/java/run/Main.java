package run;
import config.JPAUtil;
import entities.*;
import jakarta.persistence.EntityManager;
import repository.*;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        ProductoDAO productoDAO = new ProductoDAO(em);
        CategoriaDAO categoriaDAO = new CategoriaDAO(em);
        
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Crear Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Crear Categoria");
            System.out.println("4. Listar Categorias");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    Producto p = new Producto();
                    System.out.print("Nombre: ");
                    p.setNombre(scanner.nextLine());
                    System.out.print("Precio: ");
                    p.setPrecio(scanner.nextDouble());
                    System.out.print("Stock: ");
                    p.setStock(scanner.nextInt());
                    scanner.nextLine();
                    productoDAO.guardar(p);
                    System.out.println("Producto guardado");
                    break;
                    
                case 2:
                    List<Producto> productos = productoDAO.listar();
                    productos.forEach(System.out::println);
                    break;
                    
                case 3:
                    Categoria c = new Categoria();
                    System.out.print("Nombre categoria: ");
                    c.setNombre(scanner.nextLine());
                    categoriaDAO.guardar(c);
                    System.out.println("Categoria guardada");
                    break;
                    
                case 4:
                    List<Categoria> categorias = categoriaDAO.listar();
                    categorias.forEach(System.out::println);
                    break;
                    
                case 0:
                    System.out.println("Saliendo...");
                    break;
                    
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 0);

        em.close();
        scanner.close();
    }
}
