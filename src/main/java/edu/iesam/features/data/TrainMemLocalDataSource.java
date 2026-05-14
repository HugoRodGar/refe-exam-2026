package edu.iesam.features.data;

import edu.iesam.features.domain.Train;
import java.util.ArrayList;
import java.util.Objects;

public class TrainMemLocalDataSource {

    private ArrayList<Train> storage = new ArrayList<>();

    public ArrayList<Train> findAll() {
        return storage;
    }

    public void save(Train train) {
        storage.add(train);
    }

    public void delete(String trainId) {
        storage.removeIf(train -> Objects.equals(train.getId(), trainId));
    }
}
