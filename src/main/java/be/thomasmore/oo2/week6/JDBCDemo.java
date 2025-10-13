package be.thomasmore.oo2.week6;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.sql.*;

public class JDBCDemo {
    private static final Logger LOG = LoggerFactory.getLogger(JDBCDemo.class);

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/northwind",
                "postgres",
                "postgres")) {

            LOG.info("Verbonden met de database!");
            String sqlCategory = "INSERT INTO categories (category_id, category_name, description) " +
                    "VALUES (?, ?, ?)";
            String sqlProduct = "INSERT INTO products (product_id, product_name, supplier_id, category_id, quantity_per_unit, unit_price, units_in_stock, units_on_order, reorder_level, discontinued) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmtCategory = conn.prepareStatement(sqlCategory);
                    PreparedStatement stmtProduct = conn.prepareStatement(sqlProduct)) {

                    // Insert a new category
                    stmtCategory.setInt(1, 100);
                    stmtCategory.setString(2, "Non-Food");
                    stmtCategory.setString(3, "This category contains non-food items.");

                    // Insert a new product
                    stmtProduct.setInt(1, 1000);
                    stmtProduct.setString(2, "Plastic Wrap");
                    stmtProduct.setInt(3, 1);
                    stmtProduct.setInt(4, 100);
                    stmtProduct.setString(5, "50m roll");
                    stmtProduct.setBigDecimal(6, new BigDecimal("9.99"));
                    stmtProduct.setInt(7, 50);
                    stmtProduct.setInt(8, 10);
                    stmtProduct.setInt(9, 5);
                    stmtProduct.setInt(10, 0);

                    conn.setAutoCommit(false);
                    int rowsAffected = stmtCategory.executeUpdate();
                    LOG.info("Aantal rijen toegevoegd in categories: {}", rowsAffected);
                    rowsAffected = stmtProduct.executeUpdate();
                    LOG.info("Aantal rijen toegevoegd in products: {}", rowsAffected);
                    conn.commit();
            }
//            String city = "Seattle";
//            long employeeId = 5L;
//
//            String sql = "SELECT * FROM employees WHERE city = ? AND employee_id < ?";
//            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
//
//                stmt.setString(1, city);
//                stmt.setLong(2, employeeId);
//
//                var rs = stmt.executeQuery();
//                while (rs.next()) {
//                    LOG.info("Employee ID: {}, Name: {} {}",
//                            rs.getInt("employee_id"),
//                            rs.getString("last_name"),
//                            rs.getString("first_name"));
//                }
//            }
        } catch (SQLException e) {
            LOG.error("Fout bij verwerking met de database: {}", e.getMessage());
        }
    }
}
