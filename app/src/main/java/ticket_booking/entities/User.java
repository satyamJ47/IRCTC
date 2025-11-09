package ticket_booking.entities;

import java.util.List;

public class User {
    private String userId;
    private String userName;
    private String password;
    private String hashedPassword;
    private List<Ticket> bookedTickets;

    public User(){

    }

    public User(String userId, String userName, String password, String hashedPassword, List<Ticket> bookedTickets){
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.bookedTickets = bookedTickets;
    }

    public String getUserName(){
        return userName;
    }
    public void setUserName(String userName){
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public List<Ticket> getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(List<Ticket> bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public void printTickets(){
        for(int i=0;i<bookedTickets.size();i++){
            System.out.println(bookedTickets.get(i).getTicketInfo());
        }

    }

}
