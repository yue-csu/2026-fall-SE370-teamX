public class UserMeasurement {
    // Attributes
    private int ID;
    private int userID;
    private String date;
    private double chest;
    private double abdomen;
    private double thigh;

    // Constructor
    public UserMeasurement(int ID, int userID, String date, double chest, double abdomen, double thigh){
        this.ID = ID;
        this.userID = userID;
        this.date = date;
        this.chest = chest;
        this.abdomen = abdomen;
        this.thigh = thigh;
    }

    // Getters and setters
    public int getID(){
        return ID;
    }

    public int getUserID(){
        return userID;
    }

    public String getDate(){
        return date;
    }

    public double getChest(){
        return chest;
    }

    public double getAbdomen(){
        return abdomen;
    }

    public double getThigh(){
        return thigh;
    }

    public void setID(int ID){
        this.ID = ID;
    }

    public void setUserID(int userID){
        this.userID = userID;
    }

    public void setDate(String date){
        this.date = date;
    }

    public void setChest(double chest){
        this.chest = chest;
    }

    public void setAbdomen(double abdomen){
        this.abdomen = abdomen;
    }

    public void setThigh(double thigh){
        this.thigh = thigh;
    }
}
