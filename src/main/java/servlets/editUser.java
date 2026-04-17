package servlets;

import form.UpdateUserForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;

import java.io.IOException;

@WebServlet("/edit")
public class editUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String EDIT_VIEW = "/WEB-INF/edit.jsp";
    private static final String LIST_VIEW = "/WEB-INF/listerUtilisateurs.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        req.setAttribute("user", UserService.getUserById(id));
        req.setAttribute("pageTitle", "Modifier un utilisateur");
        req.getRequestDispatcher(EDIT_VIEW).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        UpdateUserForm form = new UpdateUserForm();
        form.setId(Integer.parseInt(request.getParameter("id")));
        form.setNom(request.getParameter("nom"));
        form.setPrenom(request.getParameter("prenom"));
        form.setLogin(request.getParameter("login"));
        form.setPassword(request.getParameter("password"));

        if (!form.isValid()) {
            request.setAttribute("error", form.getError());
            request.setAttribute("user", UserService.getUserById(form.getId()));
            request.setAttribute("pageTitle", "Modifier un utilisateur");
            request.getRequestDispatcher(EDIT_VIEW).forward(request, response);
            return;
        }

        UserService.updateUser(form);
        request.setAttribute("users", UserService.getAllUsers());
        request.setAttribute("pageTitle", "Liste des utilisateurs");
        request.getRequestDispatcher(LIST_VIEW).forward(request, response);
    }
}
