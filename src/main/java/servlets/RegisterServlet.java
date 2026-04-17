package servlets;

import form.AddUserForm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserService;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String REGISTER_VIEW = "/WEB-INF/register.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher(REGISTER_VIEW).forward(req, resp);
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
            request.getRequestDispatcher(REGISTER_VIEW).forward(request, response);
            return;
        }

        UserService.addUser(form);
        response.sendRedirect(request.getContextPath() + "/login?registered=1");
    }
}
