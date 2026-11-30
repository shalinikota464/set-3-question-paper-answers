import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void addProduct() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock Quantity: ");
            int quantity = sc.nextInt();

            String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    public static void viewProducts() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                System.out.println("Product ID: " + rs.getInt("product_id"));
                System.out.println("Product Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock Quantity: " + rs.getInt("stock_quantity"));

                System.out.println("----------------------");
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateProduct() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Stock Quantity: ");
            int quantity = sc.nextInt();

            String query = "UPDATE products SET stock_quantity = ? WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Updated Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deleteProduct() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM products WHERE product_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Deleted Successfully!");
            } else {
                System.out.println("Product Not Found!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    updateProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}