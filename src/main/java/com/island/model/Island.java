package com.island.model;

import com.island.config.SimulationConfig;
import com.island.model.carnivore.*;
import com.island.model.herbivore.*;

import java.util.Random;

public class Island {
    private final int width;
    private final int height;
    private final Location[][] grid;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Location[width][height];

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                grid[x][y] = new Location(x,y);
            }
        }
    }

    public Location getLocation(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return grid[x][y];
        } else {
            throw new IndexOutOfBoundsException("Ubicación fuera de la isla: (" + x + "," + y + ")");
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Location[][] getGrid() {
        return grid;
    }
    private void addRandomAnimals(int count, Animal prototype) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            try {
                Animal animal = prototype.getClass().getDeclaredConstructor().newInstance();
                grid[x][y].addAnimal(animal);
                animal.setLocation(grid[x][y]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    public void populate() {
        Random rand = new Random();

        // 🌱 Plantas
        for (int i = 0; i < SimulationConfig.INITIAL_PLANTS; i++) {
            int x = rand.nextInt(width);
            int y = rand.nextInt(height);
            grid[x][y].addPlant(new Plant());
        }

        // 🐇 Herbívoros
        addRandomAnimals(SimulationConfig.INITIAL_RABBITS, new Rabbit());
        addRandomAnimals(SimulationConfig.INITIAL_DEER, new Deer());
        addRandomAnimals(SimulationConfig.INITIAL_BUFFALO, new Buffalo());
        addRandomAnimals(SimulationConfig.INITIAL_DUCK, new Duck());
        addRandomAnimals(SimulationConfig.INITIAL_BOAR, new Boar());
        addRandomAnimals(SimulationConfig.INITIAL_HORSE, new Horse());
        addRandomAnimals(SimulationConfig.INITIAL_MOUSE, new Mouse());
        addRandomAnimals(SimulationConfig.INITIAL_GOAT, new Goat());
        addRandomAnimals(SimulationConfig.INITIAL_SHEEP, new Sheep());
        addRandomAnimals(SimulationConfig.INITIAL_CATERPILLAR, new Caterpillar());

        // 🐺 Carnívoros
        addRandomAnimals(SimulationConfig.INITIAL_WOLVES, new Wolf());
        addRandomAnimals(SimulationConfig.INITIAL_BEAR, new Bear());
        addRandomAnimals(SimulationConfig.INITIAL_FOX, new Fox());
        addRandomAnimals(SimulationConfig.INITIAL_BOA, new Boa());
        addRandomAnimals(SimulationConfig.INITIAL_EAGLE, new Eagle());
    }



}
