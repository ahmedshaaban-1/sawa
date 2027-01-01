package com.sawa.server.utils;

import com.sawa.exception.ChatException;

import java.sql.SQLException;

public interface Task<T> {
    T run() throws SQLException, ChatException;
}
