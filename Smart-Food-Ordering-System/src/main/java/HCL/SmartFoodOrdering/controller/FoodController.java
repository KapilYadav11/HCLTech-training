
package HCL.SmartFoodOrdering.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import HCL.SmartFoodOrdering.service.FoodService;
import HCL.SmartFoodOrdering.service.FoodRecommendationService;

@RestController
public class FoodController {

    @Autowired
    private FoodService defaultFoodService;

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService vegFoodService;

    @Autowired
    @Qualifier("nonVegFoodService")
    private FoodService nonVegFoodService;

    @Autowired
    private FoodRecommendationService recommendationService;

    @GetMapping("/food/default")
    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/food/veg")
    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    @GetMapping("/food/nonveg")
    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/food/recommendation")
    public Map<String, Object> getRecommendation() {
        return recommendationService.getRecommendedFood();
    }
}
