package navigation.Model;

public class Duty {
  private String officerName;
  private String date;
  private String time;
  private String dutyType;
  private String shift;

  public Duty() {

  }

  public Duty(String officerName, String date, String time, String dutyType, String shift) {
    this.officerName = officerName;
    this.date = date;
    this.time = time;
    this.dutyType = dutyType;
    this.shift = shift;
  }

  public String getOfficerName() {
    return officerName;
  }

  public String getDate() {
    return date;
  }

  public String getTime() {
    return time;
  }

  public String getDutyType() {
    return dutyType;
  }

  public String getShift() {
    return shift;
  }
}