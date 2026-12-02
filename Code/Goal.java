public class goal {
    // Attributes
    private int ID;
    private int userID;
    private int targetValue;
    private int currentValue;
    private String targetDate;
    private String type;
    private String status;

    //Constructor
    public void Workout(int ID, int userID, int targetValue, int currentValue, String targetDate, String type, String status){
        this.ID = ID;
        this.userID = userID;
        this.targetValue = targetValue;
        this.currentValue = currentValue;
        this.targetDate = targetDate;
        this.type = type;
        this.status = status;
    }
    //Getters and setters
     public int getID() {
        return ID;
    }

    public int getUserID() {
        return userID;
    }

    public int getTargetValue() {
        return targetValue;
    }

    public int getCurrentValue() {
        return currentValue;
    }

    public String getTargetDate() {
        return targetDate;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setTargetValue(int targetValue) {
        this.targetValue = targetValue;
    }

    public void setCurrentValue(int currentValue) {
        this.currentValue = currentValue;
    }

    public void setTargetDate(String targetDate) {
        this.targetDate = targetDate;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
