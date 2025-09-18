package com.island.model.carnivore;

import com.island.model.*;

public class Wolf extends Carnivore {

    public Wolf() {
        this.weight = 50;
        this.maxCountPerLocation = 30;
        this.maxSpeed = 3;
        this.foodNeeded = 8;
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
        int x = current.getX(), y = current.getY();
        int newX = x + (int)(Math.random() * (2 * maxSpeed + 1)) - maxSpeed;
        int newY = y + (int)(Math.random() * (2 * maxSpeed + 1)) - maxSpeed;

        if (newX < 0 || newY < 0 || newX >= island.length || newY >= island[0].length) return;

        Location destination = island[newX][newY];
        synchronized (current) { current.removeAnimal(this); }
        synchronized (destination) { destination.addAnimal(this); }

        System.out.println("Wolf moved from (" + x + "," + y + ") to (" + newX + "," + newY + ")");
    }

    @Override
    public void reproduce(Location location) {
        long count = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive())
                .count();

        if (count >= 2 && location.countAnimals(this.getClass()) < maxCountPerLocation) {
            Wolf baby = new Wolf();
            location.addAnimal(baby);
            baby.setLocation(location);
            System.out.println("🐺 Nació un lobo en (" + location.getX() + "," + location.getY() + ")");
        }
    }
}
