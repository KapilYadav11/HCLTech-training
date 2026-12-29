
package HCL.SmartFoodOrdering.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class FoodRecommendationService {

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService foodService;

    public Map<String, Object> getRecommendedFood() {

        return foodService.getFoodDetails();

    }
}
