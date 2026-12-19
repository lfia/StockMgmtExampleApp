package proj;
import javax.persistence.*;
@Entity
public class Employee
{
    private int employeeID;
    private String name;
    private String username;
    private String password;
    private String isAdmin;

    @Id
    public int getEmployeeID() {
        return employeeID;
    }
    public void setEmployeeID(int newID) {
        employeeID = newID;
    }

    @Id
    public String getName() {
        return name;
    }
    public void setName(String newName) {
        name = newName;
    }

    @Id
    public String getUsername() {
        return username;
    }
    public void setUsername(String newUsername) {
        username = newUsername;
    }

    @Id
    public String getPassword() {
        return password;
    }
    public void setPassword(String newPassword) {
        password = newPassword;
    }

    @Id
    public String getIsAdmin() {
        return isAdmin;
    }
    public void setIsAdmin(String thisAdminStatus) {
        isAdmin = thisAdminStatus;
    }
}
