import java.util.*;

class Movie {
    private String movieName;
    private int totalSeats;
    private int bookedSeats;

    public Movie(String movieName, int totalSeats) {
        this.movieName = movieName;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
    }

    public String getMovieName() {
        return movieName;
    }

    public int getAvailableSeats() {
        return totalSeats - bookedSeats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= getAvailableSeats()) {
            bookedSeats += seats;
            return true;
        } else {
            return false;
        }
    }

    public void displayMovieDetails() {
        System.out.println("🎬 " + movieName + " - Available Seats: " + getAvailableSeats());
    }
}

public class MovieTicketBooking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sample Movies
        Movie[] movies = {
            new Movie("RRR", 100),
            new Movie("Pushpa 2", 80),
            new Movie("Kalki 2898 AD", 120)
        };

        boolean exit = false;

        while (!exit) {
            System.out.println("\n🎟️ Online Movie Ticket Booking System");
            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Movies:");
                    for (int i = 0; i < movies.length; i++) {
                        System.out.print((i + 1) + ". ");
                        movies[i].displayMovieDetails();
                    }
                    break;

                case 2:
                    System.out.println("\nSelect a movie to book tickets:");
                    for (int i = 0; i < movies.length; i++) {
                        System.out.println((i + 1) + ". " + movies[i].getMovieName());
                    }
                    System.out.print("Enter movie number: ");
                    int movieChoice = scanner.nextInt();

                    if (movieChoice < 1 || movieChoice > movies.length) {
                        System.out.println("❌ Invalid movie selection.");
                        break;
                    }

                    Movie selectedMovie = movies[movieChoice - 1];
                    System.out.print("Enter number of tickets to book: ");
                    int tickets = scanner.nextInt();

                    if (selectedMovie.bookSeats(tickets)) {
                        System.out.println("✅ Booking successful! Enjoy your movie: " + selectedMovie.getMovieName());
                    } else {
                        System.out.println("❌ Not enough seats available.");
                    }
                    break;

                case 3:
                    System.out.println("🙏 Thank you for using the system. Visit again!");
                    exit = true;
                    break;

                default:
                    System.out.println("❗ Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
