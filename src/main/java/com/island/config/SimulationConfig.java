package com.island.config;

import com.island.model.carnivore.*;
import com.island.model.herbivore.*;
public class SimulationConfig {
    //Tamaño de la isla
    public static final int ISLAND_WIDTH = 20;
    public static final int ISLAND_HEIGHT = 20;

    // Numero de ciclos de simulacion
    public static final int MAX_CYCLES = 10;

    // Probabilidad de regeneracion de plantas por celda (0.0 a 1.0)
    public static final double PLANT_REGEN_PROBABILITY = 0.1;

    // Poblacion inicial
    public static final int INITIAL_RABBITS = 2;
    public static final int INITIAL_WOLVES = 1;
    public static final int INITIAL_PLANTS = 3;

    // Ubicacion inicial - despues hacerlo Aleatorio

    // Herbívoros
    public static final int INITIAL_DEER = 2;
    public static final int INITIAL_BUFFALO = 2;
    public static final int INITIAL_DUCK = 2;
    public static final int INITIAL_BOAR = 2;
    public static final int INITIAL_HORSE = 2;
    public static final int INITIAL_MOUSE = 2;
    public static final int INITIAL_GOAT = 2;
    public static final int INITIAL_SHEEP = 2;
    public static final int INITIAL_CATERPILLAR = 2;

    // Carnívoros
    public static final int INITIAL_BEAR = 1;
    public static final int INITIAL_FOX = 1;
    public static final int INITIAL_BOA = 1;
    public static final int INITIAL_EAGLE = 1;


    public static final int START_X = 2;
    public static final int START_Y = 2;
}
