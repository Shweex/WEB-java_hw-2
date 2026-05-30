package ua.goit.web.hw2;

import ua.goit.web.hw2.model.LongestProject;
import ua.goit.web.hw2.model.MaxProjectCountClient;
import ua.goit.web.hw2.model.MaxSalaryWorker;
import ua.goit.web.hw2.model.ProjectPrice;
import ua.goit.web.hw2.model.YoungestEldestWorker;
import ua.goit.web.hw2.util.SqlQueryExecutor;

import java.sql.Connection;
import java.util.List;

public class DatabaseQueryService {

    public List<MaxProjectCountClient> findMaxProjectsClient() throws Exception {
        String sql = SqlQueryExecutor.readSql("sql/find_max_projects_client.sql");
        return SqlQueryExecutor.executeQuery(getConnection(), sql, rs ->
                new MaxProjectCountClient(rs.getString("NAME"), rs.getInt("PROJECT_COUNT"))
        );
    }

    public List<LongestProject> findLongestProject() throws Exception {
        String sql = SqlQueryExecutor.readSql("sql/find_longest_project.sql");
        return SqlQueryExecutor.executeQuery(getConnection(), sql, rs ->
                new LongestProject(rs.getInt("ID"), rs.getInt("MONTH_COUNT"))
        );
    }

    public List<MaxSalaryWorker> findMaxSalaryWorker() throws Exception {
        String sql = SqlQueryExecutor.readSql("sql/find_max_salary_worker.sql");
        return SqlQueryExecutor.executeQuery(getConnection(), sql, rs ->
                new MaxSalaryWorker(rs.getString("NAME"), rs.getInt("SALARY"))
        );
    }

    public List<YoungestEldestWorker> findYoungestEldestWorkers() throws Exception {
        String sql = SqlQueryExecutor.readSql("sql/find_youngest_eldest_workers.sql");
        return SqlQueryExecutor.executeQuery(getConnection(), sql, rs ->
                new YoungestEldestWorker(
                        rs.getString("TYPE"),
                        rs.getString("NAME"),
                        rs.getDate("BIRTHDAY")
                )
        );
    }

    public List<ProjectPrice> printProjectPrices() throws Exception {
        String sql = SqlQueryExecutor.readSql("sql/print_project_prices.sql");
        return SqlQueryExecutor.executeQuery(getConnection(), sql, rs -> {
            long price = rs.getLong("PRICE");
            if (rs.wasNull()) {
                price = 0;
            }
            return new ProjectPrice(rs.getInt("ID"), price);
        });
    }

    private Connection getConnection() {
        return Database.getInstance().getConnection();
    }

    public static void main(String[] args) throws Exception {
        DatabaseQueryService service = new DatabaseQueryService();

        System.out.println("=== findMaxProjectsClient ===");
        service.findMaxProjectsClient().forEach(System.out::println);

        System.out.println("=== findLongestProject ===");
        service.findLongestProject().forEach(System.out::println);

        System.out.println("=== findMaxSalaryWorker ===");
        service.findMaxSalaryWorker().forEach(System.out::println);

        System.out.println("=== findYoungestEldestWorkers ===");
        service.findYoungestEldestWorkers().forEach(System.out::println);

        System.out.println("=== printProjectPrices ===");
        service.printProjectPrices().forEach(System.out::println);
    }
}
