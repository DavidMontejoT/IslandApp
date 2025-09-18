package com.island.model.herbivore;

import com.island.model.Herbivore;
import com.island.model.Location;

public class Boar extends Herbivore {

    public Boar() {
        this.weight = 400;
        this.maxCountPerLocation = 50;
        this.maxSpeed = 2;
        this.foodNeeded = 50;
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

        System.out.println("Boar moved from (" + x + "," + y + ") to (" + newX + "," + newY + ")");
    }

    @Override
    public void reproduce(Location location) {
        long count = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive())
                .count();

        if (count >= 2 && location.countAnimals(this.getClass()) < maxCountPerLocation) {
            Boar baby = new Boar();
            location.addAnimal(baby);
            baby.setLocation(location);
            System.out.println("🐗 Nació un jabalí en (" + location.getX() + "," + location.getY() + ")");
        }
    }
}
