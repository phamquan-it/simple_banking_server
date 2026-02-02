/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package solution;

import entities.UserGroups;
import entities.Users;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Set;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import solution.dto.PaginatedResult;
import solution.dto.UsersDTO;
import utils.PageRequest;
import utils.PaginationUtils;

/**
 *
 * @author phamquan
 */
public class UsersServlet extends HttpServlet {

    @EJB(lookup = "UsersFacade")
    private UsersFacadeRemote usersFacade;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet UsersServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UsersServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PageRequest pageRequest = PaginationUtils.buildPageRequest(request);
        PaginatedResult<UsersDTO> page = usersFacade.findPaginated(
                pageRequest.getPageIndex(),
                pageRequest.getPageSize()
        );
        request.setAttribute("page", page);
        request.getRequestDispatcher("/users/list.jsp").forward(request, response);
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//              usersFacade.create(new Users("admin","admin", true));
//        processRequest(request, response);
//    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        String username = request.getParameter("username");
        Users user = new Users();
        user.setUsername(username);
        user.setEmail(request.getParameter("email"));
        Set<ConstraintViolation<Users>> violations = factory.getValidator().validate(user);
        if (!violations.isEmpty()) {
            for (ConstraintViolation<Users> v : violations) {
                response.getWriter().println(v.getPropertyPath() + ": " + v.getMessage());
            }
        } else {
            response.getWriter().println("All fields are valid!");
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
