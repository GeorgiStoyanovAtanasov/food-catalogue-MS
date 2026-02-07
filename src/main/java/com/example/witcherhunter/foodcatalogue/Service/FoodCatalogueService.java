package com.example.witcherhunter.foodcatalogue.Service;

import com.example.witcherhunter.foodcatalogue.Dto.FoodCataloguePage;
import com.example.witcherhunter.foodcatalogue.Dto.FoodItemDTO;
import com.example.witcherhunter.foodcatalogue.Dto.Restaurant;
import com.example.witcherhunter.foodcatalogue.Entity.FoodItem;
import com.example.witcherhunter.foodcatalogue.Mapper.FoodItemMapper;
import com.example.witcherhunter.foodcatalogue.Repository.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {
    @Autowired
    private FoodItemRepository foodItemRepository;
    @Autowired
    private RestTemplate restTemplate;

    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {
        FoodItem savedFoodItem = foodItemRepository.save(FoodItemMapper.INSTANCE.foodItemDTOToFoodItem(foodItemDTO));
        return FoodItemMapper.INSTANCE.foodItemToFoodItemDTO(savedFoodItem);
    }

    public FoodCataloguePage fetchFoodCataloguePageDetails(Long restaurantId) {
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
        return createFoodCataloguePage(foodItemList, restaurant);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Long restaurantId) {
        return restTemplate.getForObject("https://RESTAURANT-SERVICE/restaurant/fetchById/" + restaurantId, Restaurant.class);
    }

    private List<FoodItem> fetchFoodItemList(Long restaurantId) {
        return foodItemRepository.findByRestaurantId(restaurantId);
    }
}
