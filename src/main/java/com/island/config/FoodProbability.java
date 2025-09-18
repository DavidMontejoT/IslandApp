package com.island.config;

import com.island.model.herbivore.Rabbit;
import com.island.model.carnivore.Wolf;

import java.util.HashMap;
import java.util.Map;

public class FoodProbability {
    private static final Map<Class<?>, Map<Class<?>, Integer>> probabilityMap = new HashMap<>();

    static {
        // Ejemplo: Lobo puede comerse Conejo con 60% de probabilidad
        add(com.island.model.carnivore.Wolf.class, Rabbit.class, 60);
        //add(Wolf.class, Mouse.class, 80);
        //add(Wolf.class, Goat.class, 60);
       // add(Wolf.class, Sheep.class, 70);
       // add(Wolf.class, Horse.class, 10);
       // add(Wolf.class, Deer.class, 15);
      //  add(Wolf.class, Duck.class, 40);
        // ... sigue agregando según la tabla
    }

    private static void add(Class<?> predator, Class<?> prey, int chance) {
        probabilityMap
                .computeIfAbsent(predator, k -> new HashMap<>())
                .put(prey, chance);
    }

    public static int getChance(Class<?> predator, Class<?> prey) {
        return probabilityMap
                .getOrDefault(predator, new HashMap<>())
                .getOrDefault(prey, 0);
    }
}
