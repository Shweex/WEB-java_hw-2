package ua.goit.web.hw2;

import ua.goit.web.hw2.util.SqlScriptExecutor;

public class DatabaseInitService {

    private static final String INIT_SCRIPT = "sql/init_db.sql";

    public static void main(String[] args) throws Exception {
        SqlScriptExecutor.executeScript(Database.getInstance().getConnection(), INIT_SCRIPT);
        System.out.println("Database initialized successfully.");
    }
}
