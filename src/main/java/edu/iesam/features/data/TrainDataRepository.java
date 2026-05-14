package edu.iesam.features.data;

import edu.iesam.features.domain.Train;
import edu.iesam.features.domain.TrainRepository;
import java.util.ArrayList;

public class TrainDataRepository implements TrainRepository {

    private TrainMemLocalDataSource trainMemLocalDataSource;

    public TrainDataRepository(TrainMemLocalDataSource trainMemLocalDataSource) {
        this.trainMemLocalDataSource = new TrainMemLocalDataSource();
    }

    @Override
    public ArrayList<Train> getTrains() {
        return TrainMemLocalDataSource.findAll();
    }

    @Override
    public void saveTrain(Train train) {
        return TrainMemLocalDataSource.save(Train);
    }

    @Override
    public void deleteTrain(String id) {
        return TrainMemLocalDataSource.delete(id);
    }

}
