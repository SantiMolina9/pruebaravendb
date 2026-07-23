package org.ejemplo;

import net.ravendb.client.documents.DocumentStore;
import net.ravendb.client.documents.IDocumentStore;
import net.ravendb.client.documents.session.IDocumentSession;
import net.ravendb.client.serverwide.DatabaseRecord;
import net.ravendb.client.serverwide.operations.CreateDatabaseOperation;
import net.ravendb.client.serverwide.operations.DeleteDatabasesOperation;
import org.ejemplo.model.Producto;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String dbName = "Northwind";

        // Inicializamos el almacén de documentos
        try (IDocumentStore store = new DocumentStore(new String[]{ "http://127.0.0.1:8080" }, dbName)) {
            store.initialize();
            System.out.println(">>> Conectado al servidor RavenDB.");

            // 1. Borrar la base de datos existente si es que ya existe
            System.out.println(">>> Eliminando base de datos antigua...");
            try {
                // El parámetro 'true' indica que barra también los archivos del disco (Hard Delete)
                store.maintenance().server().send(new DeleteDatabasesOperation("AlmacenDB", true));
                System.out.println(">>> Base de datos eliminada.");
            } catch (Exception e) {
                System.out.println(">>> No se pudo borrar (probablemente no existía aún). Continuando...");
            }

            // 2. Crear la nueva base de datos desde Java
            System.out.println(">>> Creando la base de datos '" + dbName + "' desde código...");
            DatabaseRecord dbRecord = new DatabaseRecord(dbName);
            store.maintenance().server().send(new CreateDatabaseOperation(dbRecord));
            System.out.println(">>> ¡Base de datos creada con éxito!");

            // 3. Insertar el lote de 10 productos nuevos en una sola sesión
            /*try (IDocumentSession session = store.openSession()) {
                System.out.println(">>> Preparando los 10 productos...");

                String[] nombres = {
                        "Notebook Pro 15", "Teclado Mecánico Wireless", "Monitor Gamer 27 IPS",
                        "Placa de Video RTX", "Memoria RAM 16GB DDR5", "Disco Sólido SSD 1TB",
                        "Auriculares Bluetooth ANC", "Cámara Web Full HD", "Router Wi-Fi 6", "Gabinete ATX RGB"
                };
                String[] marcas = {"ASUS", "LogiTech", "Samsung", "MSI", "Corsair", "Kingston", "Sony", "Redragon", "TP-Link", "Sentey"};
                double[] precios = {1200.00, 95.50, 299.99, 450.00, 80.00, 85.00, 140.00, 65.00, 89.99, 110.00};
                int[] stocks = {5, 15, 10, 3, 25, 40, 12, 18, 20, 8};

                for (int i = 0; i < 10; i++) {
                    Producto p = new Producto();
                    p.setNombre(nombres[i]);
                    p.setMarca(marcas[i]);
                    p.setPrecio(precios[i]);
                    p.setStock(stocks[i]);

                    session.store(p); // Se encola en la sesión local
                }

                System.out.println(">>> Impactando lote en el servidor...");
                session.saveChanges(); // Un solo viaje HTTP para los 10 productos
                System.out.println(">>> ¡Lote de 10 productos guardado correctamente!");
            }*/

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}