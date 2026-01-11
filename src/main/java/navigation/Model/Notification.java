// package navigation.Model;

// import java.util.Date;

// public class Notification {
//     private String type;
//     private String title;
//     private String message;
//     private Date timestamp;
//     private boolean isRead;

//     // Constructor
//     public Notification(String type, String title, String message, Date timestamp, boolean isRead) {
//         this.type = type;
//         this.title = title;
//         this.message = message;
//         this.timestamp = timestamp;
//         this.isRead = isRead;
//     }

//     // Getters
//     public String getType() {
//         return type;
//     }

//     public String getTitle() {
//         return title;
//     }

//     public String getMessage() {
//         return message;
//     }

//     public Date getTimestamp() {
//         return timestamp;
//     }

//     public boolean getIsRead() {
//         return isRead;
//     }

//     // Optional: Setters (if needed)
//     public void setType(String type) {
//         this.type = type;
//     }

//     public void setTitle(String title) {
//         this.title = title;
//     }

//     public void setMessage(String message) {
//         this.message = message;
//     }

//     public void setTimestamp(Date timestamp) {
//         this.timestamp = timestamp;
//     }

//     public void setIsRead(boolean isRead) {
//         this.isRead = isRead;
//     }
// }
















package navigation.Model;
import java.util.Date; 


public class Notification {
    private String type;         
    private String title;        
    private String message;      
    private Date timestamp;      
    private Boolean isRead;      
    private String targetOfficer; 
   
    public Notification() {
        
    }

   
    public Notification(String type, String title, String message, Date timestamp, Boolean isRead, String targetOfficer) {
        this.type = type;
        this.title = title;
        this.message = message;
        this.timestamp = timestamp;
        this.isRead = isRead;
        this.targetOfficer = targetOfficer;
    }

    // --- Getters for all fields ---
    // Getters are necessary for TableView's PropertyValueFactory and for retrieving data.

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public String getTargetOfficer() {
        return targetOfficer;
    }

    // --- Setters for all fields ---
    // Setters are necessary for Firebase Firestore's .toObject(Notification.class)
    // to populate the object's fields from the document's data.

    public void setType(String type) {
        this.type = type;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public void setTargetOfficer(String targetOfficer) {
        this.targetOfficer = targetOfficer;
    }
}