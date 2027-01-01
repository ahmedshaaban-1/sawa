package com.sawa.server.dao;


import com.sawa.dto.UserDto;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Optional;

public class UserDao {
    public record Credentials(UserDto user, String password_hash) {
    }

    private final DataSource db;

    public UserDao(DataSource db) {
        this.db = db;
    }

    public void create(String dispalyedName, String username, String phone, String hashedPassword) throws SQLException {
        String sql = "insert into users (display_name, username, phone, password_hash) values (?, ?, ?, ?)";

        try (Connection connection = db.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, dispalyedName);
            ps.setString(2, username);
            ps.setString(3, phone);
            ps.setString(4, hashedPassword);
            ps.executeUpdate();
        }catch (SQLException e){
            if ("23505".equals(e.getSQLState())) {
                String message = e.getMessage();

                if (message.contains("users_username_key")) {
                    throw new SQLException("This username is already taken");
                }

                if (message.contains("users_phone_key")) {
                    throw new SQLException("This phone number is already exist");
                }
            }

            throw e;
        }
    }

    public Optional<Credentials> find(String usernameOrPhone) throws SQLException {
        String sql = "select * from users where username = ? or phone = ?";

        try (Connection connection = db.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, usernameOrPhone);
            ps.setString(2, usernameOrPhone);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                Timestamp seen = rs.getTimestamp("last_seen_at");
                UserDto user = new UserDto(rs.getString("user_id"), rs.getString("username"), rs.getString("display_name"), rs.getString("avatar_url"), seen == null ? null : seen.toInstant());

                return Optional.of(new Credentials(user, rs.getString("password_hash")));
            }
        }
    }
}
