package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import doa.UserDao;

import java.io.IOException;

@WebServlet("/edit")
public class editUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String EDIT_USER_VIEW = "/WEB-INF/edit.jsp";
    private static final String LIST_USER_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        User user = UserDao.getById(id);
        req.setAttribute("user", user);
        req.setAttribute("pageTitle", "Modifier un utilisateur");
        req.getRequestDispatcher(EDIT_USER_VIEW).forward(req, resp);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank()
                || login == null || login.isBlank() || password == null || password.isBlank()) {
            request.setAttribute("error", "Tous les champs sont obligatoires.");
            request.setAttribute("user", UserDao.getById(id));
            request.getRequestDispatcher(EDIT_USER_VIEW).forward(request, response);
            return;
        }

        if (UserDao.loginExistsForOther(login.trim(), id)) {
            request.setAttribute("error", "Ce login est déjà utilisé par un autre utilisateur.");
            request.setAttribute("user", UserDao.getById(id));
            request.getRequestDispatcher(EDIT_USER_VIEW).forward(request, response);
            return;
        }

        UserDao.update(new User(id, nom.trim(), prenom.trim(), login.trim(), password));
        request.setAttribute("users", UserDao.getAll());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_USER_VIEW).forward(request, response);
    }
}
