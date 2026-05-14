package edu.iesam.features.domain;

public class SaveTrainUseCase {

    private TrainRepository trainRepository;

    public SaveTrainUseCase (TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public Train execute(Train train) {
        return TrainRepository.saveTrain(train);
    }

}
