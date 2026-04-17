package servlets;

import form.AddUserForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;

import java.io.IOException;

@WebServlet("/add")
public class AddUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String ADD_VIEW  = "/WEB-INF/ajout.jsp";
    private static final String LIST_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("pageTitle", "Ajouter un utilisateur");
        req.getRequestDispatcher(ADD_VIEW).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        AddUserForm form = new AddUserForm();
        form.setNom(request.getParameter("nom"));
        form.setPrenom(request.getParameter("prenom"));
        form.setLogin(request.getParameter("login"));
        form.setPassword(request.getParameter("password"));

        if (!form.isValid()) {
            request.setAttribute("error", form.getError());
            request.setAttribute("form", form);
            request.setAttribute("pageTitle", "Ajouter un utilisateur");
            request.getRequestDispatcher(ADD_VIEW).forward(request, response);
            return;
        }

        UserService.addUser(form);
        request.setAttribute("users", UserService.getAllUsers());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_VIEW).forward(request, response);
    }
}
