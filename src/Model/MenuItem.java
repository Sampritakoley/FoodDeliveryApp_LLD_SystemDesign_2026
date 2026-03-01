package Model;

import Enums.CuisineType;
import Enums.FoodType;

public class MenuItem {
    private final int Id;
    private final String name;
    private final double price;
    private final FoodType foodType;
    private final CuisineType cuisineType;
    static int maxId=0;

    public MenuItem(String name,
                    double price,
                    FoodType foodType,
                    CuisineType cuisineType) {
        this.Id =++maxId ;
        this.name = name;
        this.price = price;
        this.foodType = foodType;
        this.cuisineType = cuisineType;
    }
    public int getId(){
        return this.Id;
    }
    public boolean isVeg() {
        return foodType == FoodType.VEG;
    }
    public double getPrice(){
        return this.price;
    }
    public FoodType getFoodType() { return foodType; }
    public CuisineType getCuisineType() { return cuisineType; }
}
