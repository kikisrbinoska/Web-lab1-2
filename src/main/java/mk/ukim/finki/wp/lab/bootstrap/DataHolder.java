package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = null;
    public static List<Dish> dishes = null;

    @PostConstruct
    public void init() {
        dishes = new ArrayList<>();
        dishes.add(new Dish("1", "Pineapple pizza", "Italian", 15));
        dishes.add(new Dish("2", "Sushi Roll", "Japanese", 20));
        dishes.add(new Dish("3", "Tacos al Pastor", "Mexican", 12));
        dishes.add(new Dish("4", "Croissant", "French", 8));
        dishes.add(new Dish("5", "Chicken Biryani", "Indian", 18));

        chefs = new ArrayList<>();
        chefs.add(new Chef(1L, "Kiki", "Srbinoska", "Pro chef", new ArrayList<>()));
        chefs.add(new Chef(2L, "Gordon", "Ramsay", "Famous for Hell's Kitchen, MasterChef, and multiple Michelin-starred restaurants", new ArrayList<>()));
        chefs.add(new Chef(3L, "Jamie", "Oliver", "Known for healthy cooking and popular TV shows", new ArrayList<>()));
        chefs.add(new Chef(4L, "Nusret", "Edasnd", "Renowned for his steakhouses and signature salt-sprinkling style", new ArrayList<>()));
        chefs.add(new Chef(5L, "Alain", "Ducasse", "One of the chefs with the most Michelin stars in the world", new ArrayList<>()));
    }
}