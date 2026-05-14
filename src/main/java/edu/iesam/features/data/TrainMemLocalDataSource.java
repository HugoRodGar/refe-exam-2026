package edu.iesam.features.data;

import edu.iesam.features.domain.Train;
import java.util.ArrayList;
import java.util.Objects;

public class TrainMemLocalDataSource {

    private static TrainMemLocalDataSource instance = null;

    private ArrayList<Train> storage = new ArrayList<>();

    public static ArrayList<Train> findAll() {
        return storage;
    }

    public TrainMemLocalDataSource() {
        storage.add(new Train("1","Tren1","1578","15"));
        storage.add(new Train("2","Tren2","5879","10"));
        storage.add(new Train("3","Tren3","67981","21"));
    }

    public static void save(Train train) {
        storage.add(train);
    }

    public void delete(String trainId) {
        storage.removeIf(train -> Objects.equals(train.getId(), trainId));
    }

    public static TrainMemLocalDataSource newInstance() {
        if (instance == null) {
            instance = new TrainMemLocalDataSource();
        }
        return instance;
    }
}
