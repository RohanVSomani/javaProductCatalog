
package servlet;

import dao.ProductDAO;
import model.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UpdateProductServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        request.getParameter("productId")
                );

        String name = request.getParameter("name");
        String category = request.getParameter("category");
        double price =
                Double.parseDouble(
                        request.getParameter("price")
                );

        Product p =
                new Product(id, name, category, price);

        ProductDAO.updateProduct(p);

        response.sendRedirect("index.jsp");
    }
}
