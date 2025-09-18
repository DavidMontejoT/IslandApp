package com.island.model.herbivore;

import com.island.model.Herbivore;
import com.island.model.Location;

public class Mouse extends Herbivore {

    public Mouse() {
        this.weight = 0.05;
        this.maxCountPerLocation = 500;
        this.maxSpeed = 1;
        this.foodNeeded = 0.01;
    }

    @Override
    public void move(Location[][] island) {
        Location current = null;

        for (Location[] row : island) {
            for (Location loc : row) {
                if (loc.getAnimals().contains(this)) {
                    current = loc;
                    break;
                }
            }
        }

        if (current == null) return;
        int x = current.getX();
        int y = current.getY();

        int newX = x + (int)(Math.random() * (4 * maxSpeed + 1)) - maxSpeed;
        int newY = y + (int)(Math.random() * (3 * maxSpeed + 1)) - maxSpeed;

        if (newX < 0 || newY < 0 || newX >= island.length || newY >= island[0].length) return;

        Location destination = island[newX][newY];

        synchronized (current) { current.removeAnimal(this); }
        synchronized (destination) { destination.addAnimal(this); }

        System.out.println("Mouse moved from (" + x + "," + y + ") to (" + newX + "," + newY + ")");
    }

    @Override
    public void reproduce(Location location) {
        long count = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive())
                .count();

        if (count >= 2 && location.countAnimals(this.getClass()) < maxCountPerLocation) {
            Mouse baby = new Mouse();
            location.addAnimal(baby);
            baby.setLocation(location);
            System.out.println("🐁 Nació un ratón en (" + location.getX() + "," + location.getY() + ")");
        }
    }
}
