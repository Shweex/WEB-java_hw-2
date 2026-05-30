package ua.goit.web.hw2.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class SqlScriptExecutor {

    private SqlScriptExecutor() {
    }

    public static void executeScript(Connection connection, String filePath) throws IOException, SQLException {
        String sql = Files.readString(Path.of(filePath));
        String[] statements = sql.split(";");

        try (Statement statement = connection.createStatement()) {
            for (String rawStatement : statements) {
                String trimmed = rawStatement.trim();
                if (!trimmed.isEmpty()) {
                    statement.execute(trimmed);
                }
            }
        }
    }
}
