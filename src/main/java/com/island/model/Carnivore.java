package com.island.model;

import java.util.List;
import java.util.Map;

public abstract class Carnivore extends Animal {



    @Override
    public void eat(Location location) {
        List<Animal> prey = location.getAnimals().stream()
                .filter(a -> a instanceof Herbivore && a.isAlive())
                .toList();

        if (!prey.isEmpty()) {
            Animal victim = prey.get(0);
            System.out.println("🐺 Lobo va a comer a " + victim.getClass().getSimpleName() + " en (" + location.getX() + "," + location.getY() + ")");
            victim.die();
            location.removeAnimal(victim);
            this.hasEaten = true;
            this.hungerCycles = 0;
        } else {
            this.hasEaten = false;
            this.hungerCycles++;
            System.out.println("🥺 Lobo no encontró comida en (" + location.getX() + "," + location.getY() + ")");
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
    Map<Class<? extends Animal>, Map<Class<? extends Animal>, Integer>> probabilityTable;


}
