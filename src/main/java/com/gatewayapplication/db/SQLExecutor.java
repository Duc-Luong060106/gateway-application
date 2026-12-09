package com.gatewayapplication.db;

import java.sql.*;

public class SQLExecutor {

    public String executeSql(String sqlStatement) throws SQLException {
        String sqlResult = "";
        sqlStatement = sqlStatement.trim();

        try (Connection connection = ConnectionConfig.getConnection();
             Statement statement = connection.createStatement()) {

            if (sqlStatement.length() >= 6) {
                String sqlType = sqlStatement.substring(0, 6);
                if (sqlType.equalsIgnoreCase("select")) {
                    try (ResultSet resultSet = statement.executeQuery(sqlStatement)) {
                        sqlResult = SQLUtil.getHtmlTable(resultSet);
                    }
                } else {
                    int i = statement.executeUpdate(sqlStatement);
                    if (i == 0) {
                        sqlResult = "<p>The statement executed successfully.</p>";
                    } else {
                        sqlResult = "<p>The statement executed successfully.<br>"
                                + i + " row(s) affected.</p>";
                    }
                }
            }
        }
        return sqlResult;
    }
}