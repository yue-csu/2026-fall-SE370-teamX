//CLASSES User class should include all of these


public class ProgressTracker {
    // Attributes (month/years progress)
    private int ID;
    private int userID;
    private String timeframe;
    private String metricType;
    private String dataPoints;

    // Constructor
    public ProgressTracker(int ID, int userID, String timeframe, String metricType, String dataPoints){
        this.ID = ID;
        this.userID = userID;
        this.timeframe = timeframe;
        this.metricType = metricType;
        this.dataPoints = dataPoints;
    }

    // Getters and setters
    public int getID(){
        return ID;
    }

    public int getUserID(){
        return userID;
    }

    public String getTimeframe(){
        return timeframe;
    }

    public String getMetricType(){
        return metricType;
    }

    public String getDataPoints(){
        return dataPoints;
    }

    public void setID(int ID){
        this.ID = ID;
    }

    public void setUserID(int userID){
        this.userID = userID;
    }

    public void setTimeframe(String timeframe){
        this.timeframe = timeframe;
    }

    public void setMetricType(String metricType){
        this.metricType = metricType;
    }

    public void setDataPoints(String dataPoints){
        this.dataPoints = dataPoints;
    }
}
