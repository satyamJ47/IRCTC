package ticket_booking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import ticket_booking.entities.Train;

public class TrainService {
    private static final String TRAIN_PATH = "app/src/main/resources/localDb/trains.json";
    ObjectMapper objectMapper = new ObjectMapper();
    List<Train> trainList;
    Train train;
    public TrainService(){
        train = new Train();
        try{
            loadTrains();
        }
        catch(IOException e){
            System.out.println("Message: "+e);
            return;
        }
    }
    
    List<Train> searchTrains(String source, String destination){
        return trainList.stream().filter(train->validTrains(train,source,destination)).collect(Collectors.toList());
    }

    List<Train> getAllTrains(){
        return trainList;
    }

    boolean validTrains(Train train,String source, String destination){
        Integer sourceIndx = -1,destinationIndx=-1;
        Integer i = 0;
        for (Map.Entry<String, String> station : train.getStations().entrySet()) {
            System.out.println("Station: " + station.getKey());
            if(station.getKey().equals(source))sourceIndx = i;
            if(station.getKey().equals(destination))destinationIndx = i;
            i++;
        }
        System.out.println(sourceIndx+" "+destinationIndx);
        if(sourceIndx>=destinationIndx || sourceIndx==-1 || destinationIndx==-1)return false;
        return true;
    }
    
    void loadTrains()throws IOException{
        File trainFile = new File(TRAIN_PATH);
         trainList = objectMapper.readValue(trainFile,new TypeReference<List<Train>>(){});
    }
    
    void updateSeats(Train train){
        Integer indx = -1;
        for(Integer i=0;i<trainList.size();i++){
            if (trainList.get(i).getTrainNo().equals(train.getTrainNo())) {
                indx = i;
                break;
            }
        }

        List<List<Integer>>s = train.getSeats();
        for(Integer i=0;i<s.size();i++){
            for(Integer j=0;j<s.get(0).size();j++){
                System.out.print(s.get(i).get(j));
            }
            System.out.println();
        }

        trainList.get(indx).setSeats(train.getSeats());
        try{
            saveFile(trainList,TRAIN_PATH);
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Train seats updated.");
    }

    void saveFile(List<Train>trainList, String filePath)throws IOException{
        File userFile = new File(filePath);
        objectMapper.writeValue(userFile,trainList);
    }
}
