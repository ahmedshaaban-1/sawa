package com.sawa.server;

import com.sawa.server.db.Database;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ServerApp {
    public static void main(String[] args) throws SQLException {
        try {
            DataSource dataSource = Database.getDataSource();

            String query = "SELECT * FROM users";

            try (
                    Connection conn = dataSource.getConnection();
                    Statement stm = conn.createStatement();
                    ResultSet res = stm.executeQuery(query)
            ) {
                while (res.next()) {
                    System.out.println(res.getRow());
                }
            }
        } finally {
            Database.close();
        }
    }
}
