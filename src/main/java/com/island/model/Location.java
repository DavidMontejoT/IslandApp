package com.island.model;

import java.util.ArrayList;
import java.util.List;

public class Location {
    private final int x;
    private final int y;
    private final List<Animal> animals = new ArrayList<>();
    private final List<Plant> plants = new ArrayList<>();

    public Location(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() {return y; }

    public synchronized void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public synchronized void removeAnimal (Animal animal) {
        animals.remove(animal);
    }





    public synchronized void addPlant(Plant plant) {
        plants.add(plant);

    }

    public synchronized  List<Animal> getAnimals(){
        return new ArrayList<>(animals); // copia para evitar modificaicion externa
    }

    public synchronized List<Plant> getPlants () {
        return new ArrayList<>(plants);
    }

    public synchronized int countAnimals (Class<? extends Animal> type) {
        return  (int) animals.stream().filter(a -> a.getClass() == type && a.isAlive()).count();
    }

    public  synchronized  boolean hasFoodFor (Animal predator) {
        if (predator instanceof Carnivore){
            return animals.stream().anyMatch(a -> a instanceof Herbivore && a.isAlive());
        } else if (predator instanceof Herbivore) {
            return !plants.isEmpty();
        }
        return false;
    }
}
