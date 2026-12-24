package org.bits.web.assignment_6.servlet;

import java.io.IOException;
import org.bits.web.assignment_6.dao.UserDAO;
import org.bits.web.assignment_6.entity.Users;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Authenticate")
public class Authenticate extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext application = getServletContext();
        UserDAO userDAO = (UserDAO) application.getAttribute("userDAO");

        String userName = request.getParameter("userName");
        String password = request.getParameter("password");

        Users loggedInUser = userDAO.authenticate(userName, password);

        if (loggedInUser != null) {
            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", loggedInUser);
            response.sendRedirect("category.jsp");
        } else {
            response.sendRedirect("login.html?error=1");
        }
    }
}