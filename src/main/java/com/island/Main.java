package com.island;

import com.island.config.SimulationConfig;
import com.island.model.*;

public class Main {
    public static void main(String[] args) {
        Island island = new Island(SimulationConfig.ISLAND_WIDTH, SimulationConfig.ISLAND_HEIGHT);
        island.populate(); // ahora usa todos los animales definidos en SimulationConfig

        Simulation simulation = new Simulation(island, SimulationConfig.MAX_CYCLES);
        simulation.run();
    }
}
