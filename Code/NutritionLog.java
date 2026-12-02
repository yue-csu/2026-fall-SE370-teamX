public class NutritionLog {
    // Attributes
    private int ID;
    private int userID;
    private String date;
    private int calories;
    private int protein;
    private int carbs;
    private int fat;

    // Constructor
    public NutritionLog(int ID, int userID, String date, int calories, int protein, int carbs, int fat){
        this.ID = ID;
        this.userID = userID;
        this.date = date;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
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

    public int getCalories(){
        return calories;
    }

    public int getProtein(){
        return protein;
    }

    public int getCarbs(){
        return carbs;
    }

    public int getFat(){
        return fat;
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

    public void setCalories(int calories){
        this.calories = calories;
    }

    public void setProtein(int protein){
        this.protein = protein;
    }

    public void setCarbs(int carbs){
        this.carbs = carbs;
    }

    public void setFat(int fat){
        this.fat = fat;
    }
}
