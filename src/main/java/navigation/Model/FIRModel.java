package navigation.Model;
public class FIRModel {
    private String officerName;
    private String firNumber;
    private String description;

    public FIRModel(String officerName, String firNumber, String description) {
        this.officerName = officerName;
        this.firNumber = firNumber;
        this.description = description;
    }

    public String getOfficerName() {
        return officerName;
    }

    public String getFirNumber() {
        return firNumber;
    }

    public String getDescription() {
        return description;
    }
}