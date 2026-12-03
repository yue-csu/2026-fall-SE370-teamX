package model;

public class FoodEntry {

    private String name;
    private String serving;
    private int caloriesPerServing;
    private double proteinPerServing;
    private double quantity;
    private boolean custom;

    public FoodEntry(
            String name,
            String serving,
            int caloriesPerServing,
            double proteinPerServing,
            double quantity,
            boolean custom
    ) {

        this.name = name;
        this.serving = serving;
        this.caloriesPerServing = caloriesPerServing;
        this.proteinPerServing = proteinPerServing;
        this.quantity = quantity;
        this.custom = custom;
    }

    public String getName() {
        return name;
    }

    public String getServing() {
        return serving;
    }

    public int getCaloriesPerServing() {
        return caloriesPerServing;
    }

    public double getProteinPerServing() {
        return proteinPerServing;
    }

    public double getQuantity() {
        return quantity;
    }

    public boolean isCustom() {
        return custom;
    }

    public int getTotalCalories() {

        return (int)
                Math.round(
                        caloriesPerServing
                                *
                        quantity
                );
    }

    public double getTotalProtein() {

        return proteinPerServing
                *
                quantity;
    }

    public void setName(
            String name
    ) {
        this.name = name;
    }

    public void setServing(
            String serving
    ) {
        this.serving = serving;
    }

    public void setCaloriesPerServing(
            int caloriesPerServing
    ) {
        this.caloriesPerServing =
                caloriesPerServing;
    }

    public void setProteinPerServing(
            double proteinPerServing
    ) {
        this.proteinPerServing =
                proteinPerServing;
    }

    public void setQuantity(
            double quantity
    ) {
        this.quantity =
                quantity;
    }

    @Override
    public String toString() {

        return String.format(
                "%s — %.1f × %s — %d cal — %.1fg protein",
                name,
                quantity,
                serving,
                getTotalCalories(),
                getTotalProtein()
        );
    }
}