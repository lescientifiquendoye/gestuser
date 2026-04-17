package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import doa.UserDao;

@WebServlet("/delete")
public class DeleteUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String LIST_USER_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        UserDao.delete(id);
        request.setAttribute("users", UserDao.getAll());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_USER_VIEW).forward(request, response);
    }
}
