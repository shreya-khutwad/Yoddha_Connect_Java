package navigation.Model;

// package navigation.Model;

// public class Training {
//     public Training(){}
//     private String officerName, trainingTopic, date, trainerName,location;

//         public Training(String officerName, String trainingTopic, String date, String trainerName,String location) {
//             this.officerName = officerName;
//             this.trainingTopic = trainingTopic;
//             this.date = date;
//             this.trainerName = trainerName;
//             this.location=location;
//         }

//         public String getOfficerName() { return officerName; }
//         public String getTrainingTopic() { return trainingTopic; }
//         public String getDate() { return date; }
//         public String getTrainerName() { return trainerName; }
//         public String getLocation(){return location;}
//     }

public class Training {
    private String officerName;
    private String trainingTopic;
    private String date;
    private String trainerName;
    private String location; // Make sure this field exists

    // Constructor
    public Training(String officerName, String trainingTopic, String date, String trainerName, String location) {
        this.officerName = officerName;
        this.trainingTopic = trainingTopic;
        this.date = date;
        this.trainerName = trainerName;
        this.location = location;
    }

    // Getters for all fields
    public String getOfficerName() {
        return officerName;
    }

    public String getTrainingTopic() {
        return trainingTopic;
    }

    public String getDate() {
        return date;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public String getLocation() {
        // This is the crucial method that the TableView is looking for
        return location;
    }
}