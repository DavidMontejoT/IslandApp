package com.island.utils;

import com.island.model.Location;
import com.island.model.Animal;

public class MovementUtils {

    public static Location findLocation(Animal animal, Location[][] island) {
        for (Location[] row : island) {
            for (Location loc : row) {
                if (loc.getAnimals().contains(animal)) {
                    return loc;
                }
            }
        }
        return null;
    }

    public static boolean isValid(int x, int y, Location[][] island) {
        return x >= 0 && y >= 0 && x < island.length && y < island[0].length;
    }
}
