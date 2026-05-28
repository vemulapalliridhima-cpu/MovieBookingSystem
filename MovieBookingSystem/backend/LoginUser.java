import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginUser {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/moviebooking",
                "root",
                "ridhima"
            );

            String email = "ridhima@gmail.com";
            String password = "1234";

            PreparedStatement ps = con.prepareStatement(
                "select * from users where email=? and password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                System.out.println("Login Successful!");

            }

            else{

                System.out.println("Invalid Login!");

            }

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

}