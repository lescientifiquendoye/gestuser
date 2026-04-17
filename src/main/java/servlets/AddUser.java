package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import doa.UserDao;

import java.io.IOException;

@WebServlet("/add")
public class AddUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String AJOUT_USER_VIEW = "/WEB-INF/ajout.jsp";
    private static final String LIST_USER_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("pageTitle", "Ajouter un utilisateur");
        req.getRequestDispatcher(AJOUT_USER_VIEW).forward(req, resp);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank()
                || login == null || login.isBlank() || password == null || password.isBlank()) {
            request.setAttribute("error", "Tous les champs sont obligatoires.");
            request.setAttribute("pageTitle", "Ajouter un utilisateur");
            request.getRequestDispatcher(AJOUT_USER_VIEW).forward(request, response);
            return;
        }

        if (UserDao.loginExists(login.trim())) {
            request.setAttribute("error", "Ce login est déjà utilisé. Veuillez en choisir un autre.");
            request.setAttribute("pageTitle", "Ajouter un utilisateur");
            request.getRequestDispatcher(AJOUT_USER_VIEW).forward(request, response);
            return;
        }

        UserDao.add(new User(0, nom.trim(), prenom.trim(), login.trim(), password));
        request.setAttribute("users", UserDao.getAll());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_USER_VIEW).forward(request, response);
    }
}
