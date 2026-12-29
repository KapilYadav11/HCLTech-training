
package HCL.SmartFoodOrdering.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class VegFoodService implements FoodService {

    @Override
    public Map<String, Object> getFoodDetails() {

        Map<String, Object> food = new HashMap<>();

        food.put("foodType", "Vegetarian");
        food.put("foodName", "Paneer Butter Masala");
        food.put("price", 220);
        food.put("availability", "Available");

        return food;
    }
}
