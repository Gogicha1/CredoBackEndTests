package DB;

import java.sql.*;

public class DBManager {
    private static final String URL = "jdbc:sqlite:test_results.db";

    private static void createTableIfNotExists(Connection conn) throws Exception {

        String createTable = """
            CREATE TABLE IF NOT EXISTS test_results (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                test_name TEXT,
                status TEXT,
                execution_time DATETIME
            )
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTable);
        }
    }

    public static void saveResult(String testName, String status) {

        String updateQuery = """
            UPDATE test_results
            SET status = ?, execution_time = ?
            WHERE test_name = ?
        """;

        String insertQuery = """
            INSERT INTO test_results (test_name, status, execution_time)
            VALUES (?, ?, ?)
        """;

        try (Connection conn = DriverManager.getConnection(URL)) {

            createTableIfNotExists(conn);

            Timestamp now = new Timestamp(System.currentTimeMillis());

            try (PreparedStatement update = conn.prepareStatement(updateQuery)) {

                update.setString(1, status);
                update.setTimestamp(2, now);
                update.setString(3, testName);

                int rowsUpdated = update.executeUpdate();

                if (rowsUpdated == 0) {

                    try (PreparedStatement insert = conn.prepareStatement(insertQuery)) {

                        insert.setString(1, testName);
                        insert.setString(2, status);
                        insert.setTimestamp(3, now);

                        insert.executeUpdate();
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}