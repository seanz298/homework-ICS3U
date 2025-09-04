public class main {
    public static void main(String[] args) {
        int ticketsSold = 10; // Initial tickets sold on the first day
        
        // Loop through each of the 7 days
        for (int day = 1; day <= 7; day++) {
            System.out.println("Day " + day + ": " + ticketsSold + " tickets sold");
            ticketsSold++; // Increase the number of tickets sold by 1 each day
        }
    }
}
