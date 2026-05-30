package ua.goit.web.hw2;

import ua.goit.web.hw2.util.SqlScriptExecutor;

public class DatabasePopulateService {

    private static final String POPULATE_SCRIPT = "sql/populate_db.sql";

    public static void main(String[] args) throws Exception {
        SqlScriptExecutor.executeScript(Database.getInstance().getConnection(), POPULATE_SCRIPT);
        System.out.println("Database populated successfully.");
    }
}
