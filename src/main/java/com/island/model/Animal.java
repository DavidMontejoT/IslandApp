package com.island.model;

public abstract class Animal {

    protected double weight;
    protected int maxSpeed;
    protected double EatNeeded;
    protected int maxCountPerLocation;
    protected double foodNeeded;

    protected boolean isAlive = true;
    protected boolean hasEaten = false;
    protected int age = 0;
    protected int hungerCycles = 0;

    protected static final int MAX_AGE = 20;
    protected static final int MAX_HUNGER = 5;

    protected Location location;

    public abstract void eat(Location location);
    public abstract void move(Location[][] island);
    public abstract void reproduce(Location location);

    public void updateCycle() {
        age++;
        if (!hasEaten) hungerCycles++;
        else hungerCycles = 0;
        checkVitalSigns();
        hasEaten = false;
    }

    protected void checkVitalSigns() {
        if (age >= MAX_AGE || hungerCycles >= MAX_HUNGER) {
            die();
        }
    }

    public boolean hasEaten() {
        return hasEaten;
    }

    public void setHasEaten(boolean hasEaten) {
        this.hasEaten = hasEaten;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void die() {
        isAlive = false;
        if (location != null) {
            System.out.println("💀 " + getClass().getSimpleName() + " murió en (" + location.getX() + "," + location.getY() + ")");
        } else {
            System.out.println("💀 " + getClass().getSimpleName() + " murió (ubicación desconocida)");
        }
    }

    public int getAge() {
        return age;
    }

    public int getHungerCycles() {
        return hungerCycles;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }
}
