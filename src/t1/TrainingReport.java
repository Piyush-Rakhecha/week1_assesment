package t1;

import java.util.List;

public class TrainingReport {

    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void printReport() {
        System.out.println("Trainee Details:");

        Trainee topPerformer = null;
        double highestScore = Double.MIN_VALUE;

        for (Trainee trainee : trainees) {
            trainee.displayDetails();
            double score = trainee.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topPerformer = trainee;
            }
        }

        if (topPerformer != null) {
            System.out.println("Top Performer: " + topPerformer.getName() + " with a score of " + highestScore);
        }
    }
}