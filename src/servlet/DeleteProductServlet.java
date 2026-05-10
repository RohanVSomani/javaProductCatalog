
package servlet;

import dao.ProductDAO;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class DeleteProductServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        request.getParameter("id")
                );

        ProductDAO.deleteProduct(id);

        response.sendRedirect("index.jsp");
    }
}
