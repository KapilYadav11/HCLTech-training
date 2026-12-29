
package HCL.SmartFoodOrdering.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    @Override
    public Map<String, Object> getFoodDetails() {

        Map<String, Object> food = new HashMap<>();

        food.put("foodType", "Non-Vegetarian");
        food.put("foodName", "Chicken Biryani");
        food.put("price", 280);
        food.put("availability", "Available");

        return food;
    }
}
