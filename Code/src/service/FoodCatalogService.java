package service;

import model.FoodEntry;

import java.util.ArrayList;
import java.util.List;

public class FoodCatalogService {

    private final List<FoodEntry> foodCatalog;

    public FoodCatalogService() {

        foodCatalog =
                new ArrayList<>();

        loadFoods();
    }

    private void loadFoods() {

        // Protein foods

        addFood(
                "Chicken Breast",
                "3 oz cooked",
                128,
                26
        );

        addFood(
                "Turkey Breast",
                "3 oz cooked",
                125,
                26
        );

        addFood(
                "Lean Ground Beef",
                "3 oz cooked",
                180,
                22
        );

        addFood(
                "Salmon",
                "3 oz cooked",
                177,
                17
        );

        addFood(
                "Tuna",
                "3 oz",
                100,
                22
        );

        addFood(
                "Shrimp",
                "3 oz cooked",
                84,
                20
        );

        addFood(
                "Egg",
                "1 large",
                72,
                6
        );

        addFood(
                "Egg Whites",
                "3 egg whites",
                51,
                11
        );

        addFood(
                "Greek Yogurt",
                "170 g container",
                100,
                17
        );

        addFood(
                "Cottage Cheese",
                "1/2 cup",
                110,
                14
        );

        addFood(
                "Milk",
                "1 cup",
                122,
                8
        );

        addFood(
                "Tofu",
                "1/2 cup",
                94,
                10
        );

        addFood(
                "Black Beans",
                "1/2 cup",
                114,
                8
        );

        addFood(
                "Lentils",
                "1/2 cup cooked",
                115,
                9
        );

        // Carbohydrates

        addFood(
                "White Rice",
                "1 cup cooked",
                205,
                4
        );

        addFood(
                "Brown Rice",
                "1 cup cooked",
                216,
                5
        );

        addFood(
                "Oatmeal",
                "1 cup cooked",
                154,
                6
        );

        addFood(
                "Sweet Potato",
                "1 medium",
                112,
                2
        );

        addFood(
                "Potato",
                "1 medium",
                161,
                4
        );

        addFood(
                "Whole Wheat Bread",
                "1 slice",
                80,
                4
        );

        addFood(
                "Banana",
                "1 medium",
                105,
                1
        );

        addFood(
                "Apple",
                "1 medium",
                95,
                0
        );

        // Other common foods

        addFood(
                "Peanut Butter",
                "2 tbsp",
                190,
                7
        );

        addFood(
                "Almonds",
                "1 oz",
                164,
                6
        );

        addFood(
                "Avocado",
                "1/2 avocado",
                120,
                2
        );

        addFood(
                "Cheddar Cheese",
                "1 oz",
                113,
                7
        );
    }

    private void addFood(
            String name,
            String serving,
            int calories,
            double protein
    ) {

        foodCatalog.add(
                new FoodEntry(
                        name,
                        serving,
                        calories,
                        protein,
                        1.0,
                        false
                )
        );
    }

    public List<FoodEntry> getAllFoods() {

        return new ArrayList<>(
                foodCatalog
        );
    }

    public List<FoodEntry> searchFoods(
            String searchText
    ) {

        List<FoodEntry> results =
                new ArrayList<>();

        if (
                searchText == null
                        ||
                searchText.trim().isEmpty()
        ) {

            return getAllFoods();
        }

        String search =
                searchText
                        .trim()
                        .toLowerCase();

        for (
                FoodEntry food
                :
                foodCatalog
        ) {

            if (
                    food.getName()
                            .toLowerCase()
                            .contains(
                                    search
                            )
            ) {

                results.add(
                        food
                );
            }
        }

        return results;
    }

    public FoodEntry createEntry(
            FoodEntry catalogFood,
            double quantity
    ) {

        return new FoodEntry(
                catalogFood.getName(),
                catalogFood.getServing(),
                catalogFood.getCaloriesPerServing(),
                catalogFood.getProteinPerServing(),
                quantity,
                false
        );
    }
}