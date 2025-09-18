package com.island.model;

import java.util.List;

public abstract class Herbivore extends Animal {

    @Override
    public void eat(Location location) {
        List<Plant> plants = location.getPlants();
        if (!plants.isEmpty()) {
            plants.remove(0);
            this.hasEaten = true;
            this.hungerCycles = 0;
        } else {
            this.hasEaten = false;
            this.hungerCycles++;
        }

        this.age++;
        checkVitalSigns();

        if (age > MAX_AGE * 0.8) {
            System.out.println("⚠️ " + this.getClass().getSimpleName() + " viejo en (" + location.getX() + "," + location.getY() + ")");
        }
        if (hungerCycles >= MAX_HUNGER - 2) {
            System.out.println("🥵 " + this.getClass().getSimpleName() + " hambriento en (" + location.getX() + "," + location.getY() + ")");
        }
    }
}
