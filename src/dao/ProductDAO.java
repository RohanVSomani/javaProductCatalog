package dao;

import db.DBConnection;
import model.Product;

import java.sql.*;
import java.util.ArrayList;

public class ProductDAO {

    public static ArrayList<Product> getAllProducts() {

        ArrayList<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM products"
                    );

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));

                list.add(p);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    public static void addProduct(Product p) {

        try {

            System.out.println("Inside DAO");

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO products VALUES(?,?,?,?)"
                    );

            System.out.println("Prepared Statement Created");

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());

            System.out.println("Executing Insert");

            ps.executeUpdate();

            System.out.println("Inserted into database");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public static void deleteProduct(int id) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM products WHERE productId=?"
                    );

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public static void updateProduct(Product p) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "UPDATE products SET name=?, category=?, price=? WHERE productId=?"
                    );

            ps.setString(1, p.getName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getProductId());

            ps.executeUpdate();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public static Product getProductById(int id) {

        Product p = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM products WHERE productId=?"
                    );

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                p = new Product();

                p.setProductId(rs.getInt("productId"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getDouble("price"));
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return p;
    }
}