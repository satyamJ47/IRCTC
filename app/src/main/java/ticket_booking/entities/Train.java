package ticket_booking.entities;

import java.util.List;
import java.util.Map;

public class Train {
    private String trainNo;
    private String trainName;
    private List<List<Integer>> seats;
    Map<String, String>stations;

    public Train(){}

    public Train(String trainNo, String trainName, List<List<Integer>> seats, Map<String, String> stations) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.seats = seats;
        this.stations = stations;
    }


    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }

    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public Map<String, String> getStations() {
        return stations;
    }

    public void setStations(Map<String, String> stations) {
        this.stations = stations;
    }
}
