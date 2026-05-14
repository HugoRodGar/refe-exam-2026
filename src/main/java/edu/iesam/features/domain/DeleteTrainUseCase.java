package edu.iesam.features.domain;

public class DeleteTrainUseCase {

    private TrainRepository trainRepository;

    public DeleteTrainUseCase(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public Train execute(String id) {
        return TrainRepository.deleteTrains(id);
    }

}
