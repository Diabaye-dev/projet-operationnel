package com.ecommerce;

import com.ecommerce.model.Client;
import com.ecommerce.model.Order;
import com.ecommerce.model.OrderDetail;
import com.ecommerce.model.Product;
import com.ecommerce.service.ClientService;
import com.ecommerce.service.OrderDetailService;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.ProductService;
import com.ecommerce.util.DatabaseConnection;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Application E-Commerce ===\n");

        ClientService clientService = new ClientService();
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();
        OrderDetailService orderDetailService = new OrderDetailService();

        try {
            testClients(clientService);
            testProducts(productService);
            testOrders(orderService, clientService);
            testOrderDetails(orderDetailService, orderService, productService);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'exécution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeConnection();
        }
    }

    private static void testClients(ClientService clientService) {
        System.out.println("--- Test Clients ---");
        
        List<Client> clients = clientService.getAllClients();
        System.out.println("Liste des clients:");
        clients.forEach(System.out::println);

        Client newClient = new Client();
        newClient.setFirstname("Paul");
        newClient.setLastname("Durand");
        newClient.setEmail("paul.durand@email.com");
        
        Client savedClient = clientService.createClient(newClient);
        System.out.println("\nNouveau client créé: " + savedClient);

        System.out.println();
    }

    private static void testProducts(ProductService productService) {
        System.out.println("--- Test Produits ---");
        
        List<Product> products = productService.getAllProducts();
        System.out.println("Liste des produits:");
        products.forEach(System.out::println);

        Product newProduct = new Product();
        newProduct.setName("Casque audio");
        newProduct.setDescription("Casque Bluetooth avec réduction de bruit");
        newProduct.setPrice(149.99);
        
        Product savedProduct = productService.createProduct(newProduct);
        System.out.println("\nNouveau produit créé: " + savedProduct);

        System.out.println();
    }

    private static void testOrders(OrderService orderService, ClientService clientService) {
        System.out.println("--- Test Commandes ---");
        
        List<Order> orders = orderService.getAllOrders();
        System.out.println("Liste des commandes:");
        orders.forEach(System.out::println);

        var firstClient = clientService.getAllClients().stream().findFirst();
        if (firstClient.isPresent()) {
            Order newOrder = new Order();
            newOrder.setDate(LocalDate.now());
            newOrder.setQuantity(2);
            newOrder.setTotalPrice(299.98);
            newOrder.setClientId(firstClient.get().getId());
            
            Order savedOrder = orderService.createOrder(newOrder);
            System.out.println("\nNouvelle commande créée: " + savedOrder);
        }

        System.out.println();
    }

    private static void testOrderDetails(OrderDetailService orderDetailService, 
                                         OrderService orderService, 
                                         ProductService productService) {
        System.out.println("--- Test Détails de Commande ---");
        
        List<OrderDetail> orderDetails = orderDetailService.getAllOrderDetails();
        System.out.println("Liste des détails de commande:");
        orderDetails.forEach(System.out::println);

        var firstOrder = orderService.getAllOrders().stream().findFirst();
        var firstProduct = productService.getAllProducts().stream().findFirst();
        
        if (firstOrder.isPresent() && firstProduct.isPresent()) {
            OrderDetail newDetail = new OrderDetail();
            newDetail.setPrix(firstProduct.get().getPrice());
            newDetail.setQuantite(1);
            newDetail.setOrderId(firstOrder.get().getId());
            newDetail.setProductId(firstProduct.get().getId());
            
            OrderDetail savedDetail = orderDetailService.createOrderDetail(newDetail);
            System.out.println("\nNouveau détail de commande créé: " + savedDetail);
        }

        System.out.println();
    }
}
