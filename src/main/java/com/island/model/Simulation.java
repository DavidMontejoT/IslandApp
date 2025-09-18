package com.island.model;

import com.island.config.SimulationConfig;

import java.util.*;
import java.util.concurrent.*;

public class Simulation {
    private final Island island;
    private final int maxCycles;

    public Simulation(Island island, int maxCycles) {
        this.island = island;
        this.maxCycles = maxCycles;
    }

    public void runCycle() {
        Location[][] grid = island.getGrid();
        List<Future<?>> futures = new ArrayList<>();
        ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

        for (int x = 0; x < island.getWidth(); x++) {
            for (int y = 0; y < island.getHeight(); y++) {
                Location location = grid[x][y];

                Callable<Void> task = () -> {
                    List<Animal> snapshot;
                    synchronized (location) {
                        snapshot = List.copyOf(location.getAnimals());
                    }

                    for (Animal animal : snapshot) {
                        if (!animal.isAlive()) continue;

                        animal.move(grid);
                        Location newLoc = findLocationOf(animal, grid);
                        if (newLoc != null && animal.isAlive()) {
                            animal.eat(newLoc);
                            animal.reproduce(newLoc);
                            animal.updateCycle();
                        }
                    }
                    return null;
                };

                futures.add(executor.submit(task));
            }
        }

        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        regeneratePlants();
        executor.shutdown();
    }

    public boolean isExtinct() {
        for (Location[] row : island.getGrid()) {
            for (Location loc : row) {
                if (loc.getAnimals().stream().anyMatch(Animal::isAlive)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void run() {
        System.out.println("🧵 Núcleos disponibles: " + Runtime.getRuntime().availableProcessors());
        ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

        for (int cycle = 1; cycle <= maxCycles; cycle++) {
            System.out.println("\n🔄 Ciclo " + cycle);
            Location[][] grid = island.getGrid();
            List<Future<?>> futures = new ArrayList<>();

            for (int x = 0; x < island.getWidth(); x++) {
                for (int y = 0; y < island.getHeight(); y++) {
                    Location location = grid[x][y];

                    Callable<Void> task = () -> {
                        List<Animal> snapshot;
                        synchronized (location) {
                            snapshot = List.copyOf(location.getAnimals());
                        }

                        for (Animal animal : snapshot) {
                            if (!animal.isAlive()) continue;

                            animal.move(grid);
                            Location newLoc = findLocationOf(animal, grid);
                            if (newLoc != null && animal.isAlive()) {
                                animal.eat(newLoc);
                                animal.reproduce(newLoc);
                                animal.updateCycle();
                            }
                        }
                        return null;
                    };

                    futures.add(executor.submit(task));
                }
            }

            for (Future<?> future : futures) {
                try {
                    future.get();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            regeneratePlants();
            printStats();
        }

        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private Location findLocationOf(Animal animal, Location[][] grid) {
        for (Location[] row : grid) {
            for (Location loc : row) {
                synchronized (loc) {
                    if (loc.getAnimals().contains(animal)) {
                        return loc;
                    }
                }
            }
        }
        return null;
    }

    private void regeneratePlants() {
        for (Location[] row : island.getGrid()) {
            for (Location loc : row) {
                if (Math.random() < SimulationConfig.PLANT_REGEN_PROBABILITY) {
                    loc.addPlant(new Plant());
                }
            }
        }
    }

    private void printStats() {
        Map<String, Integer> counts = new HashMap<>();
        Map<String, Integer> ageSums = new HashMap<>();
        int totalPlants = 0;

        for (Location[] row : island.getGrid()) {
            for (Location loc : row) {
                for (Animal animal : loc.getAnimals()) {
                    if (animal.isAlive()) {
                        String type = animal.getClass().getSimpleName();
                        counts.put(type, counts.getOrDefault(type, 0) + 1);
                        ageSums.put(type, ageSums.getOrDefault(type, 0) + animal.getAge());
                    }
                }
                totalPlants += loc.getPlants().size();
            }
        }

        System.out.println("📊 Estadísticas:");
        for (String type : counts.keySet()) {
            int count = counts.get(type);
            double avgAge = (double) ageSums.get(type) / count;
            System.out.println(" - " + type + ": " + count + " | Edad promedio: " + String.format("%.2f", avgAge));
        }
        System.out.println("🌿 Plantas: " + totalPlants);
        System.out.println("-----------------------");
    }
}
