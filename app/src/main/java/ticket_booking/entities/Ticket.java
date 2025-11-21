package ticket_booking.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Ticket {
    private String ticketNo;
    private String userId;
    private Train train;
    private List<Integer>seat;
    private String boardingPoint;
    private String droppingPoint;
    private String timeOfTravel;

    public Ticket(){

    }

    public Ticket(String ticketNo, String userId, Train train, List<Integer>seat, String boardingPoint, String droppingPoint, String timeOfTravel) {
        this.ticketNo = ticketNo;
        this.userId = userId;
        this.train = train;
        this.seat = seat;
        this.boardingPoint = boardingPoint;
        this.droppingPoint = droppingPoint;
        this.timeOfTravel = timeOfTravel;
    }

    public String getTicketNo() {
        return ticketNo;
    }

    public void setTicketNo(String ticketNo) {
        this.ticketNo = ticketNo;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public List<Integer> getSeat() {
           return seat;
    }

    public void setSeat(List<Integer> seat) {
        this.seat = seat;
    }

    public String getBoardingPoint() {
        return boardingPoint;
    }

    public void setBoardingPoint(String boardingPoint) {
        this.boardingPoint = boardingPoint;
    }

    public String getDroppingPoint() {
        return droppingPoint;
    }

    public void setDroppingPoint(String droppingPoint) {
        this.droppingPoint = droppingPoint;
    }

    public String getTimeOfTravel() {
        return timeOfTravel;
    }

    public void setTimeOfTravel(String timeOfTravel) {
        this.timeOfTravel = timeOfTravel;
    }

    String getTicketInfo(){
        return String.format("Ticket %s belongs to %s of %s from %s to %s on %s",ticketNo,userId,train.getTrainName(),boardingPoint,droppingPoint,timeOfTravel);
    }
}
