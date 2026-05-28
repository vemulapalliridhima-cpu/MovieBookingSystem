import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BookTicket {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/moviebooking",
                "root",
                "ridhima"
            );

            String movie = "Amaran";
            String seat = "1";
            int price = 150;

            PreparedStatement ps = con.prepareStatement(
                "insert into bookings(movie_name,seat_no,total_price) values(?,?,?)"
            );

            ps.setString(1, movie);
            ps.setString(2, seat);
            ps.setInt(3, price);

            ps.executeUpdate();

            System.out.println("Ticket Booked Successfully!");

        }

        catch(Exception e){

            System.out.println(e);

        }

    }

}