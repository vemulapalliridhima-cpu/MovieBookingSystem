import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class RegisterUser {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/moviebooking",
                "root",
                "ridhima"
            );

            String name = "Ridhima";
            String email = "ridhima@gmail.com";
            String password = "1234";

            PreparedStatement ps = con.prepareStatement(
                "insert into users(name,email,password) values(?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            System.out.println("User Registered Successfully!");

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

}