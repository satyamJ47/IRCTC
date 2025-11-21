package ticket_booking.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.IntStream;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
// import com.fasterxml.jackson.core.JsonParser;

import ticket_booking.entities.Ticket;
import ticket_booking.entities.Train;
import ticket_booking.entities.User;

public class UserBookingService {
    private User user;
    private static List<User> userList ;
    
    private static final String USER_PATH = "app/src/main/resources/localDb/users.json";
    ObjectMapper objectMapper = new ObjectMapper();
    
    public UserBookingService()throws IOException{
        loadFile(USER_PATH);
    }
    
    public UserBookingService(User user)throws IOException{
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        this.user = user;
        // File userFile = new File(USER_PATH);  
        // userList = objectMapper.readValue(userFile, new TypeReference<List<User>>(){});
        loadFile(USER_PATH);
    }
    
    public void signin(User user1) throws IOException{
        userList.add(user1);
        saveFile(userList,USER_PATH);
        // File userFile = new File(USER_PATH);  
        // objectMapper.writeValue(userFile, userList);
        System.out.println("User "+ user1.getUserId() +"signed in successfully.");
    }
    
    public boolean login(){
        Optional<User>foundUser =  userList.stream().filter(user1->user1.getUserId().equals(user.getUserId()) && user1.getPassword().equals(user.getPassword())).findFirst();
        return foundUser.isPresent();
    }

    public void myBookings(){
        Optional<User>foundUser = userList.stream().filter(user1->user1.getUserId().equals(user.getUserId()) && user1.getPassword().equals(user.getPassword())).findFirst();
        if(foundUser.isPresent())foundUser.get().printTickets();
    }

    public void bookSeats(String source , String destination){
        System.out.println(user.getUserId()+".bookSeat()");
        List<Train> trainList = null;
        Optional<User>foundUser = userList.stream().filter(user1->user1.getUserId().equals(user.getUserId()) && user1.getPassword().equals(user.getPassword())).findFirst();
        TrainService trainService = null;
        if(foundUser.isPresent()){
             trainService = new TrainService();
            trainList = trainService.searchTrains(source,destination); 
        }
        else System.out.println("Please Login to book tickets");
        // return trainList;
        Train selectedTrain = null;
        if(trainList!=null)
        selectedTrain =  selectTrain(trainList,source,destination);
        else  System.out.println("No trains are available");

        List<Integer> seatsIndex = selectSeat(selectedTrain,source,destination);
        Integer row = seatsIndex.get(0);
        Integer col = seatsIndex.get(1);
        List<List<Integer>>seats = selectedTrain.getSeats();
        seats.get(row).set(col, 0);
        selectedTrain.setSeats(seats);
        trainService.updateSeats(selectedTrain);
        
    }

    public Train selectTrain(List<Train>trainList,String boardingPoint,String droppingPoint){
        System.out.println(user.getUserId()+".selectTrain()");
        Scanner sc = new Scanner(System.in);
        System.out.println("Available trains: ");
        Integer i = 1;
        for (Train train : trainList) {
            System.out.println(i +". " +train.getTrainName() + ":  "+train.getSource()+" -> "+train.getDestination());
        }
        System.out.println("Select Option: ");
        Integer trainOption = sc.nextInt();
        if(trainOption<1 || trainOption>trainList.size())return null;
                        // while(trainOption<1 && trainOption>trainList.size()){System.out.println("Pleaese Select Option: ");trainOption = sc.nextInt();}
        
        return trainList.get(trainOption-1);              
    }

    public void changePassword(){
        if(user != null){
            String newPassword;
            Scanner sc = new Scanner(System.in); 
            System.out.println("Enter new password: ");
            newPassword = sc.next();
            int index = IntStream.range(0, userList.size())
                .filter(i -> userList.get(i).getUserId().equals(user.getUserId()))
                .findFirst()
                .orElse(-1);

            userList.get(index).setPassword(newPassword);
            try{saveFile(userList, USER_PATH);}
            catch(IOException e){
                System.out.println(e.getMessage());
            }            
        } 
        else{
            System.out.println("Please Login");
        }
    }
 
    public void loadFile(String filePath) throws IOException{
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        File userFile = new File(filePath);  
        userList = objectMapper.readValue(userFile, new TypeReference<List<User>>(){});
    }

    public void saveFile(List<User>userList,String filePath)throws IOException{
        File userFile = new File(filePath);  
        objectMapper.writeValue(userFile, userList);
    }

    public List<Integer>selectSeat(Train train, String boardingPoint, String droppingPoint){

        Scanner sc = new Scanner(System.in);
        List<List<Integer>> seats = train.getSeats();

        System.out.println("Seats: ");
        for(Integer j=0;j<seats.size();j++){
            for(Integer i=0;i<seats.get(0).size();i++){
                System.out.print(seats.get(j).get(i)+" ");
            }
            System.out.println(); 
        }
        Integer row , col;
        System.out.print("Select row:");
        row = sc.nextInt();
        if(row<0 || row>=seats.size()){System.out.println("Invalid row");return null;}
        System.out.print("Select col:");
        col = sc.nextInt();
        if(col<0 || col>=seats.get(0).size()){System.out.println("Invalid col");return null;}
        
        System.out.println("Index check");               
        if(seats.get(row).get(col)==1){
            System.out.println("In IF");
            int index = IntStream.range(0, userList.size())
                .filter(user1 -> userList.get(user1).getUserId().equals(user.getUserId()))
                .findFirst()
                .orElse(-1);
            List<Ticket> ticketList = userList.get(index).getBookedTickets();
            Ticket ticket = new Ticket("tick1",user.getUserId(),train,Arrays.asList(row, col),boardingPoint,droppingPoint,train.getStations().get(boardingPoint));
            ticketList.add(ticket);
            userList.get(index).setBookedTickets(ticketList);
           
            for (Ticket tick : ticketList) {
                System.out.println(tick.getTicketNo() + " : "+tick.getUserId());
            }
            try{
                saveFile(userList,USER_PATH);
            }
            catch(IOException e){
                System.out.println(e.getMessage());
                return null;
            }
            System.out.println("Train: "+ train.getTrainName());
            System.out.println("Seats: "+ row+" "+col);
            System.out.println("Source: "+train.getSource());
            System.out.println("Destination: "+train.getDestination());
            System.out.println("Boarding Point: "+boardingPoint);
        }
        else System.out.println("Seat is already booked.");
        return List.of(row,col);
    }

}
  