package com.example.witcherhunter.foodcatalogue.Mapper;

import com.example.witcherhunter.foodcatalogue.Dto.FoodItemDTO;
import com.example.witcherhunter.foodcatalogue.Entity.FoodItem;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FoodItemMapper {
    FoodItemMapper INSTANCE = Mappers.getMapper(FoodItemMapper.class);

    FoodItemDTO foodItemToFoodItemDTO(FoodItem foodItem);
    FoodItem foodItemDTOToFoodItem(FoodItemDTO foodItemDTO);
}
