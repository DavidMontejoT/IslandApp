package com.island.model.herbivore;

import com.island.model.Herbivore;
import com.island.model.Location;

public class Caterpillar extends Herbivore {

    public Caterpillar() {
        this.weight = 0.01;
        this.maxCountPerLocation = 1000;
        this.maxSpeed = 0;
        this.foodNeeded = 0;
    }

    @Override
    public void move(Location[][] island) {
        // Las orugas no se mueven
    }

    @Override
    public void reproduce(Location location) {
        long count = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive())
                .count();

        if (count >= 2 && location.countAnimals(this.getClass()) < maxCountPerLocation) {
            Caterpillar baby = new Caterpillar();
            location.addAnimal(baby);
            baby.setLocation(location);
            System.out.println("🐛 Nació una oruga en (" + location.getX() + "," + location.getY() + ")");
        }
    }
}
