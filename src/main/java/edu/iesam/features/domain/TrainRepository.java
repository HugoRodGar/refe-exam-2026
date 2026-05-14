package edu.iesam.features.domain;

import java.util.ArrayList;

public interface TrainRepository {

    ArrayList<Train> getTrainsUseCase();
    void saveTrainUseCase(Train train);
    void deleteTrainUseCase(String id);

}
