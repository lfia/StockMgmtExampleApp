package proj;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import javax.transaction.Transactional;
import java.io.File;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;

public class DatabaseConnection {
    static Session databaseSession = null;
    static SessionFactory sessionFactory = null;

    public static void addEmployeeToDatabase(Employee employeeToAdd) {
        employeeToAdd.setEmployeeID(getNextID("EMPLOYEE"));
        databaseSession.beginTransaction();
        databaseSession.save(employeeToAdd);
        databaseSession.getTransaction().commit();
    }

    public static void addProductToDatabase(Product productToAdd) {
        databaseSession.beginTransaction();
        databaseSession.save(productToAdd);
        databaseSession.getTransaction().commit();
    }

    static void openDBSession() {
        // config hibernate, creation of session
        sessionFactory = new Configuration().configure().buildSessionFactory();
        // physical connection w database
        databaseSession = sessionFactory.openSession();
    }

    static void closeDBSession() {
        // close session and the session factory instances
        sessionFactory.close();
        databaseSession.close();
        sessionFactory = null;
        databaseSession = null;
    }

    public static int getNextID(String tableType) {
        Query query = null;

        if (Objects.equals(tableType, "EMPLOYEE")) {
            query = databaseSession.createQuery("select max(employeeID) from Employee");
        } else if (Objects.equals(tableType, "PRODUCT")) {
            query = databaseSession.createQuery("select max(id) from Product");
        }

        System.out.println( query.list().get(0));
        return (Integer) query.list().get(0)+1;
    }

    // getAllEmployeeInformation
    //  - Gets all string, seperated by new lines, where each line contains all information
    //    ';'-separated that is held for that employee
    public static String getAllEmployeeInformation() {

        // Get a list of all employees from database
        List<Employee> allEmployees = getAllEmployees();
        String allEmployeeInformation = "\n";
        for (Object employee : allEmployees) {

            // Get employee info as a single string
            allEmployeeInformation += readEmployee((Employee) employee);
            allEmployeeInformation += "\n";
        }
        return allEmployeeInformation;
    }

    // getAllEmployees
    //  - Returns a list obj of ALL available employees from the database
    public static List<Employee> getAllEmployees() {
        Query query = databaseSession.createQuery("from Employee");
        List<Employee> list = query.list();
        return list;
    }

    // readEmployee
    //  - Reads an input employee object and produces a single string, with fields separated
    //  by the ';' character and returns this string
    private static String readEmployee(Employee employee) {
        String employeeInformation = employee.getEmployeeID() + "; ";
        employeeInformation += employee.getName() + "; ";
        employeeInformation += employee.getUsername() + "; ";
        employeeInformation += employee.getIsAdmin();
        return employeeInformation;
    }

    // getProductInformation
    //  - Returns a List of product objects based on a given input string. If input string is
    //    empty then return all products.
    public static List<Product> getProductInformation(String searchString) {

        // Define the query to execute in MySQL
        if (searchString.equals("")) {
            searchString = "from Product";
        } else {
            searchString = "'%" + searchString + "%'";
            searchString = "from Product where Name LIKE" + searchString + "OR Area LIKE" + searchString;
        }

        // Create query using defined string
        Query searchQuery = databaseSession.createQuery(searchString);
        List<Product> getProductInformation = searchQuery.list();

        return getProductInformation;
    }

    public static void changeStockLevel(Product productToChange, Integer change) {
        // grab this product's info
        Integer prodID = productToChange.getProductID();
        Integer prodQty = productToChange.getQty();

        // get new qty
        Integer qtyMaths = (prodQty + change);

        // Start our SQL transaction
        databaseSession.beginTransaction();

        // Update qty in SQL
        String queryStr = "UPDATE Product SET qty = " + qtyMaths + " WHERE id = " + prodID;
        Query searchQuery = databaseSession.createQuery(queryStr);
        searchQuery.executeUpdate();

        // Commit to SQL db
        databaseSession.getTransaction().commit();

        // NOTE: Need to refresh database connection for some reason to refresh the values in the TableView
        closeDBSession();
        openDBSession();
    }

}
