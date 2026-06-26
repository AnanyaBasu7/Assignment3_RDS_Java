import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class SQLonRDS {

    private Connection con;

    private String url = "assignment-rds-mysql.cbsqgisqyi7p.ap-south-1.rds.amazonaws.com:3306";
    private String uid = "admin";
    private String pw = "********";

    public static void main(String[] args) {
        SQLonRDS q = new SQLonRDS();

        try {
            q.connect();

            System.out.println("\n========== DROP TABLES ==========");
            q.drop();

            System.out.println("\n========== CREATE TABLES ==========");
            q.create();

            System.out.println("\n========== INSERT RECORDS ==========");
            q.insert();

            System.out.println("\n========== QUERY ONE BEFORE DELETE ==========");
            ResultSet rs1 = q.queryOne();
            System.out.println(resultSetToString(rs1, 100));

            System.out.println("\n========== QUERY TWO BEFORE DELETE ==========");
            ResultSet rs2 = q.queryTwo();
            System.out.println(resultSetToString(rs2, 100));

            System.out.println("\n========== QUERY THREE BEFORE DELETE ==========");
            ResultSet rs3 = q.queryThree();
            System.out.println(resultSetToString(rs3, 100));

            System.out.println("\n========== DELETE RECORDS ==========");
            q.delete();

            System.out.println("\n========== QUERY ONE AFTER DELETE ==========");
            ResultSet rs4 = q.queryOne();
            System.out.println(resultSetToString(rs4, 100));

            System.out.println("\n========== QUERY TWO AFTER DELETE ==========");
            ResultSet rs5 = q.queryTwo();
            System.out.println(resultSetToString(rs5, 100));

            System.out.println("\n========== QUERY THREE AFTER DELETE ==========");
            ResultSet rs6 = q.queryThree();
            System.out.println(resultSetToString(rs6, 100));

            q.close();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void connect() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");

        String jdbcUrl = "jdbc:mysql://" + url + "/mydb?user=" + uid + "&password=" + pw;

        System.out.println("Connecting to database...");
        con = DriverManager.getConnection(jdbcUrl);
        System.out.println("Connection Successful");
    }

    public void close() throws SQLException {
        if (con != null) {
            con.close();
            System.out.println("Connection Closed");
        }
    }

    public void drop() throws SQLException {
        Statement stmt = con.createStatement();

        stmt.executeUpdate("DROP TABLE IF EXISTS stockprice");
        stmt.executeUpdate("DROP TABLE IF EXISTS company");

        System.out.println("Tables dropped successfully");

        stmt.close();
    }

    public void create() throws SQLException {
        Statement stmt = con.createStatement();

        String createCompany =
                "CREATE TABLE company (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "ticker CHAR(10), " +
                "annualRevenue DECIMAL(14,2), " +
                "numEmployees INT" +
                ")";

        String createStockPrice =
                "CREATE TABLE stockprice (" +
                "companyId INT, " +
                "priceDate DATE, " +
                "openPrice DECIMAL(10,2), " +
                "highPrice DECIMAL(10,2), " +
                "lowPrice DECIMAL(10,2), " +
                "closePrice DECIMAL(10,2), " +
                "volume INT, " +
                "PRIMARY KEY(companyId, priceDate), " +
                "FOREIGN KEY(companyId) REFERENCES company(id)" +
                ")";

        stmt.executeUpdate(createCompany);
        stmt.executeUpdate(createStockPrice);

        System.out.println("Tables created successfully");

        stmt.close();
    }

    public void insert() throws SQLException {
        Statement stmt = con.createStatement();

        int companyRows = 0;
        int stockRows = 0;

        companyRows += stmt.executeUpdate("INSERT INTO company VALUES (1, 'Apple', 'AAPL', 387540000000.00, 154000)");
        companyRows += stmt.executeUpdate("INSERT INTO company VALUES (2, 'GameStop', 'GME', 611000000.00, 12000)");
        companyRows += stmt.executeUpdate("INSERT INTO company VALUES (3, 'Handy Repair', NULL, 2000000.00, 50)");
        companyRows += stmt.executeUpdate("INSERT INTO company VALUES (4, 'Microsoft', 'MSFT', 198270000000.00, 221000)");
        companyRows += stmt.executeUpdate("INSERT INTO company VALUES (5, 'StartUp', NULL, 50000.00, 3)");

        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-15', 171.52, 173.39, 171.35, 173.19, 54091700)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-16', 172.78, 173.71, 171.66, 173.03, 56377100)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-17', 172.77, 176.15, 172.57, 174.55, 79542000)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-18', 173.75, 174.90, 173.12, 174.15, 62290100)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-19', 173.03, 173.74, 171.31, 171.52, 70211500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-22', 169.69, 169.86, 167.14, 167.57, 69026800)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-23', 167.08, 168.71, 166.65, 167.23, 54147100)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-24', 167.32, 168.11, 166.25, 167.53, 53841500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-25', 168.78, 170.14, 168.35, 170.03, 51218200)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-26', 170.57, 171.05, 163.56, 163.62, 78823500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-29', 161.15, 162.90, 159.82, 161.38, 73314000)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (1, '2022-08-30', 162.13, 162.56, 157.72, 158.91, 77906200)");

        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-15', 39.75, 40.39, 38.81, 39.68, 5243100)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-16', 39.17, 45.53, 38.60, 42.19, 23602800)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-17', 42.18, 44.36, 40.41, 40.52, 9766400)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-18', 39.27, 40.07, 37.34, 37.93, 8145400)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-19', 35.18, 37.19, 34.67, 36.49, 9525600)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-22', 34.31, 36.20, 34.20, 34.50, 5798600)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-23', 34.70, 34.99, 33.45, 33.53, 4836300)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-24', 34.00, 34.94, 32.44, 32.50, 5620300)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-25', 32.84, 32.89, 31.50, 31.96, 4726300)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-26', 31.50, 32.38, 30.63, 30.94, 4289500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-29', 30.48, 32.75, 30.38, 31.55, 4292700)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (2, '2022-08-30', 31.62, 31.87, 29.42, 29.84, 5060200)");

        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-15', 291.00, 294.18, 290.11, 293.47, 18085700)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-16', 291.99, 294.04, 290.42, 292.71, 18102900)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-17', 289.74, 293.35, 289.47, 291.32, 18253400)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-18', 290.19, 291.91, 289.08, 290.17, 17186200)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-19', 288.90, 289.25, 285.56, 286.15, 20557200)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-22', 282.08, 282.46, 277.22, 277.75, 25061100)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-23', 276.44, 278.86, 275.40, 276.44, 17527400)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-24', 275.41, 277.23, 275.11, 275.79, 18137000)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-25', 277.33, 279.02, 274.52, 278.85, 16583400)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-26', 279.08, 280.34, 267.98, 268.09, 27532500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-29', 265.85, 267.40, 263.85, 265.23, 20338500)");
        stockRows += stmt.executeUpdate("INSERT INTO stockprice VALUES (4, '2022-08-30', 266.67, 267.05, 260.66, 262.97, 22767100)");

        System.out.println("Company records inserted: " + companyRows);
        System.out.println("Stock price records inserted: " + stockRows);
        System.out.println("Company and stockprice records inserted successfully");

        stmt.close();
    }

    public void delete() throws SQLException {
        Statement stmt = con.createStatement();

        String sql =
                "DELETE FROM stockprice " +
                "WHERE priceDate < '2022-08-20' " +
                "OR companyId = (" +
                "SELECT id FROM company WHERE name = 'GameStop'" +
                ")";

        int rowsDeleted = stmt.executeUpdate(sql);

        System.out.println("Rows deleted from stockprice: " + rowsDeleted);

        stmt.close();
    }

    public ResultSet queryOne() throws SQLException {
        Statement stmt = con.createStatement();

        String sql =
                "SELECT name, annualRevenue, numEmployees " +
                "FROM company " +
                "WHERE numEmployees > 10000 " +
                "OR annualRevenue < 1000000 " +
                "ORDER BY name ASC";

        return stmt.executeQuery(sql);
    }

    public ResultSet queryTwo() throws SQLException {
        Statement stmt = con.createStatement();

        String sql =
                "SELECT c.name, c.ticker, " +
                "MIN(s.lowPrice) AS lowestPrice, " +
                "MAX(s.highPrice) AS highestPrice, " +
                "AVG(s.closePrice) AS averageClosingPrice, " +
                "AVG(s.volume) AS averageVolume " +
                "FROM company c " +
                "JOIN stockprice s ON c.id = s.companyId " +
                "WHERE s.priceDate BETWEEN '2022-08-22' AND '2022-08-26' " +
                "GROUP BY c.name, c.ticker " +
                "ORDER BY averageVolume DESC";

        return stmt.executeQuery(sql);
    }

    public ResultSet queryThree() throws SQLException {
        Statement stmt = con.createStatement();

        String sql =
                "SELECT c.name, c.ticker, s30.closePrice AS closePriceOnAug30 " +
                "FROM company c " +
                "LEFT JOIN stockprice s30 " +
                "ON c.id = s30.companyId " +
                "AND s30.priceDate = '2022-08-30' " +
                "LEFT JOIN (" +
                "SELECT companyId, AVG(closePrice) AS avgClosePrice " +
                "FROM stockprice " +
                "WHERE priceDate BETWEEN '2022-08-15' AND '2022-08-19' " +
                "GROUP BY companyId" +
                ") avgWeek " +
                "ON c.id = avgWeek.companyId " +
                "WHERE c.ticker IS NULL " +
                "OR s30.closePrice >= avgWeek.avgClosePrice * 0.90 " +
                "ORDER BY c.name ASC";

        return stmt.executeQuery(sql);
    }

    public static String resultSetToString(ResultSet rst, int maxrows) throws SQLException {
        StringBuffer buf = new StringBuffer(5000);
        int rowCount = 0;

        if (rst == null) {
            return "ERROR: No ResultSet";
        }

        ResultSetMetaData meta = rst.getMetaData();

        buf.append("Total columns: " + meta.getColumnCount());
        buf.append('\n');

        if (meta.getColumnCount() > 0) {
            buf.append(meta.getColumnName(1));
        }

        for (int j = 2; j <= meta.getColumnCount(); j++) {
            buf.append(", " + meta.getColumnName(j));
        }

        buf.append('\n');

        while (rst.next()) {
            if (rowCount < maxrows) {
                for (int j = 0; j < meta.getColumnCount(); j++) {
                    Object obj = rst.getObject(j + 1);
                    buf.append(obj);

                    if (j != meta.getColumnCount() - 1) {
                        buf.append(", ");
                    }
                }

                buf.append('\n');
            }

            rowCount++;
        }

        buf.append("Total results: " + rowCount);

        return buf.toString();
    }

    public static String resultSetMetaDataToString(ResultSetMetaData meta) throws SQLException {
        StringBuffer buf = new StringBuffer(5000);

        buf.append(meta.getColumnName(1) + " (" +
                meta.getColumnLabel(1) + ", " +
                meta.getColumnType(1) + "-" +
                meta.getColumnTypeName(1) + ", " +
                meta.getColumnDisplaySize(1) + ", " +
                meta.getPrecision(1) + ", " +
                meta.getScale(1) + ")");

        for (int j = 2; j <= meta.getColumnCount(); j++) {
            buf.append(", " + meta.getColumnName(j) + " (" +
                    meta.getColumnLabel(j) + ", " +
                    meta.getColumnType(j) + "-" +
                    meta.getColumnTypeName(j) + ", " +
                    meta.getColumnDisplaySize(j) + ", " +
                    meta.getPrecision(j) + ", " +
                    meta.getScale(j) + ")");
        }

        return buf.toString();
    }
}