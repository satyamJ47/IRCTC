package ticket_booking.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
// import com.fasterxml.jackson.core.JsonParser;

import ticket_booking.entities.User;

public class UserBookingService {
    private User user;
    private static final String USER_PATH = "app/src/main/resources/localDb/users.json";
    
    private static List<User> userList ;
    ObjectMapper objectMapper = new ObjectMapper();
    
    public UserBookingService()throws IOException{
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        File userFile = new File(USER_PATH);  
        userList = objectMapper.readValue(userFile, new TypeReference<List<User>>(){});
    }
    
    public UserBookingService(User user)throws IOException{
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        this.user = user;
        File userFile = new File(USER_PATH);  
        userList = objectMapper.readValue(userFile, new TypeReference<List<User>>(){});
    }
    
    public void signin(User user1) throws IOException{
        userList.add(user1);
        File userFile = new File(USER_PATH);  
        objectMapper.writeValue(userFile, userList);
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
}
