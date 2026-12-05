package service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dao.UserDAOInterface;
import model.Goal;
import model.DailyRecord;
import model.FoodEntry;
import model.WorkoutExercise;
import dao.DailyRecordDAO;
import java.time.LocalDate;
import model.User;
import model.UserProfile;

import java.io.IOException;
import java.nio.file.Path;

/** Imports a demonstration account from JSON. The user supplies its login password separately. */
public class DemoImportService {
    private final UserDAOInterface userDAO;
    private final AuthService authService;
    private final ObjectMapper mapper = new ObjectMapper();

    public DemoImportService(UserDAOInterface userDAO, AuthService authService) {
        this.userDAO = userDAO;
        this.authService = authService;
    }

    public User importDemo(Path jsonFile, String chosenPassword) throws IOException {
        JsonNode root = mapper.readTree(jsonFile.toFile());
        String name = requiredText(root, "name");
        String email = requiredText(root, "email");
        if (chosenPassword == null || chosenPassword.length() < 8) {
            throw new IllegalArgumentException("Choose a demo-account password with at least 8 characters.");
        }
        if (!authService.register(name, email, chosenPassword)) {
            throw new IllegalArgumentException("That email already exists, or the demo account details are invalid.");
        }

        User user = userDAO.findByEmail(email);
        JsonNode profileNode = root.path("profile");
        if (!profileNode.isMissingNode() && !profileNode.isNull()) {
            user.setProfile(new UserProfile(user.getUserId(), user.getUserId(),
                    profileNode.path("age").asInt(0),
                    profileNode.path("height").asDouble(0),
                    profileNode.path("weight").asDouble(0),
                    profileNode.path("activityLevel").asText("Not specified")));
        }

        JsonNode goalsNode = root.path("goals");
        if (!goalsNode.isMissingNode() && !goalsNode.isNull()) {
            Goal goal = new Goal(user.getUserId());
            goal.setDailyStepGoal(goalsNode.path("dailyStepGoal").asInt(0));
            goal.setDailyCalorieGoal(goalsNode.path("dailyCalorieGoal").asInt(0));
            goal.setDailyProteinGoal(goalsNode.path("dailyProteinGoal").asInt(0));
            goal.setTargetWeight(goalsNode.path("targetWeight").asDouble(0));
            goal.setWeeklyWorkoutGoal(goalsNode.path("weeklyWorkoutGoal").asInt(0));
            goal.setFitnessGoal(goalsNode.path("fitnessGoal").asText(null));
            user.setGoal(goal);
        }
        userDAO.updateUser(user);

        JsonNode dailyRecords = root.path("dailyRecords");
        if (dailyRecords.isArray()) {
            DailyRecordDAO dailyRecordDAO = new DailyRecordDAO();
            for (JsonNode day : dailyRecords) {
                LocalDate date = LocalDate.parse(requiredText(day, "date"));
                DailyRecord record = user.getOrCreateDailyRecord(date);
                record.setSteps(day.path("steps").asInt(0));
                record.setSleepHours(day.path("sleepHours").asDouble(0));
                record.setWeight(day.path("weight").asDouble(0));
                record.setCalories(day.path("calories").asInt(0));
                record.setProtein(day.path("protein").asInt(0));
                record.setBodyFat(day.path("bodyFat").asDouble(0));
                record.setChest(day.path("chest").asDouble(0));
                record.setAbdomen(day.path("abdomen").asDouble(0));
                record.setThigh(day.path("thigh").asDouble(0));
                record.setWorkoutCompleted(day.path("workoutCompleted").asBoolean(false));
                JsonNode foods = day.path("foods");
                if (foods.isArray()) {
                    for (JsonNode food : foods) {
                        record.addFood(new FoodEntry(food.path("name").asText("Food"),
                                food.path("serving").asText("1 serving"),
                                food.path("caloriesPerServing").asInt(0),
                                food.path("proteinPerServing").asDouble(0),
                                food.path("quantity").asDouble(1),
                                food.path("custom").asBoolean(false)));
                    }
                }
                JsonNode exercises = day.path("exercises");
                if (exercises.isArray()) {
                    for (JsonNode exercise : exercises) {
                        record.addExercise(new WorkoutExercise(exercise.path("name").asText("Exercise"),
                                exercise.path("sets").asInt(0), exercise.path("reps").asInt(0),
                                exercise.path("weight").asDouble(0)));
                    }
                }
                dailyRecordDAO.save(user.getUserId(), record);
            }
        }
        return user;
    }

    private String requiredText(JsonNode node, String field) {
        String value = node.path(field).asText("").trim();
        if (value.isEmpty()) throw new IllegalArgumentException("The JSON file is missing '" + field + "'.");
        return value;
    }
}
