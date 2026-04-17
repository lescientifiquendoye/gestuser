package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;

import java.io.IOException;

@WebServlet("/delete")
public class DeleteUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String LIST_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        UserService.deleteUser(id);
        request.setAttribute("users", UserService.getAllUsers());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_VIEW).forward(request, response);
    }
}
