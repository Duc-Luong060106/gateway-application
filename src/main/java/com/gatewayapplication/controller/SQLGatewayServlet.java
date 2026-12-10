package com.gatewayapplication.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;
import java.io.IOException;

import com.gatewayapplication.dao.SQLGatewayDAO;


public class SQLGatewayServlet extends HttpServlet {

    private final SQLGatewayDAO SQLExecutor = new SQLGatewayDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String sqlStatement = request.getParameter("sqlStatement");
        String sqlResult = "";
        try {
            sqlResult = SQLExecutor.executeSql(sqlStatement);
        } catch (SQLException e) {
            sqlResult = "<p>Error executing the SQL statement: <br>"
                    + e.getMessage() + "</p>";
        }

        HttpSession session = request.getSession();
        session.setAttribute("sqlResult", sqlResult);
        session.setAttribute("sqlStatement", sqlStatement);

        String url = "/index.jsp";
        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }
}