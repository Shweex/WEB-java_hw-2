package ua.goit.web.hw2.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class SqlQueryExecutor {

    @FunctionalInterface
    public interface RowMapper<T> {
        T map(ResultSet resultSet) throws SQLException;
    }

    private SqlQueryExecutor() {
    }

    public static String readSql(String filePath) throws IOException {
        return Files.readString(Path.of(filePath)).trim();
    }

    public static <T> List<T> executeQuery(Connection connection, String sql, RowMapper<T> rowMapper)
            throws SQLException {
        List<T> result = new ArrayList<>();

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                result.add(rowMapper.map(resultSet));
            }
        }

        return result;
    }
}
