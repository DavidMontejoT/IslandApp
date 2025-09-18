package com.island.view;

import com.island.config.SimulationConfig;
import com.island.model.*;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

public class IslandApp extends Application {
    private static final int CELL_SIZE = 60; // Tamaño visual de cada celda
    private static final int MAX_CYCLES = SimulationConfig.MAX_CYCLES;

    private Island island;
    private GridPane gridPane;
    private Timeline timeline;
    private Simulation simulation;
    private int cycleCount = 0;
    private Label cycleLabel;
    private Button restartButton;

    @Override
    public void start(Stage primaryStage) {
        island = new Island(SimulationConfig.ISLAND_WIDTH, SimulationConfig.ISLAND_HEIGHT);
        simulation = new Simulation(island, MAX_CYCLES);
        gridPane = new GridPane();
        cycleLabel = new Label("Ciclo: 0");

        drawEmptyGrid();

        Button startButton = new Button("▶ Iniciar Simulación");
        Button stopButton = new Button("⏹ Detener Simulación");
        restartButton = new Button("🔄 Reiniciar");
        restartButton.setVisible(false);

        startButton.setOnAction(e -> {
            island.populate();
            updateGrid();
            restartButton.setVisible(false);
            cycleCount = 0;
            cycleLabel.setText("Ciclo: 0");

            timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
                if (cycleCount >= MAX_CYCLES || simulation.isExtinct()) {
                    timeline.stop();
                    restartButton.setVisible(true);
                    System.out.println("✅ Simulación finalizada.");
                    return;
                }

                simulation.runCycle();
                updateGrid();
                cycleCount++;
                cycleLabel.setText("Ciclo: " + cycleCount);
            }));

            timeline.setCycleCount(Timeline.INDEFINITE);
            timeline.play();
        });

        stopButton.setOnAction(e -> {
            if (timeline != null) {
                timeline.stop();
                restartButton.setVisible(true);
                System.out.println("⏹ Simulación detenida manualmente.");
            }
        });

        restartButton.setOnAction(e -> {
            island = new Island(SimulationConfig.ISLAND_WIDTH, SimulationConfig.ISLAND_HEIGHT);
            simulation = new Simulation(island, MAX_CYCLES);
            drawEmptyGrid();
            cycleCount = 0;
            cycleLabel.setText("Ciclo: 0");
            restartButton.setVisible(false);
        });

        HBox controls = new HBox(10, startButton, stopButton, cycleLabel, restartButton);
        HBox legend = buildLegend();
        VBox root = new VBox(10, legend, controls, gridPane);
        Scene scene = new Scene(root);
        primaryStage.setTitle("🌍 Simulación Ecológica con Emojis");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox buildLegend() {
        HBox legend = new HBox(10);
        legend.getChildren().addAll(
                emojiLabel("🐇", "Rabbit"),
                emojiLabel("🐺", "Wolf"),
                emojiLabel("🦌", "Deer"),
                emojiLabel("🐃", "Buffalo"),
                emojiLabel("🦆", "Duck"),
                emojiLabel("🐗", "Boar"),
                emojiLabel("🐎", "Horse"),
                emojiLabel("🐁", "Mouse"),
                emojiLabel("🐐", "Goat"),
                emojiLabel("🐑", "Sheep"),
                emojiLabel("🐛", "Caterpillar"),
                emojiLabel("🦊", "Fox"),
                emojiLabel("🐻", "Bear"),
                emojiLabel("🐍", "Boa"),
                emojiLabel("🦅", "Eagle"),
                emojiLabel("🌿", "Plant")
        );
        return legend;
    }

    private VBox emojiLabel(String emoji, String name) {
        Label icon = new Label(emoji);
        icon.setFont(Font.font("Segoe UI Emoji", 24)); // ← Tamaño de íconos
        Label text = new Label(name);
        VBox box = new VBox(icon, text);
        box.setSpacing(2);
        return box;
    }

    private void drawEmptyGrid() {
        gridPane.getChildren().clear();
        for (int x = 0; x < SimulationConfig.ISLAND_WIDTH; x++) {
            for (int y = 0; y < SimulationConfig.ISLAND_HEIGHT; y++) {
                StackPane cell = new StackPane();
                cell.setPrefSize(CELL_SIZE, CELL_SIZE);
                Region background = new Region();
                background.setPrefSize(CELL_SIZE, CELL_SIZE);
                background.setStyle("-fx-background-color: #f0fff0; -fx-border-color: #aaaaaa;");
                cell.getChildren().add(background);
                gridPane.add(cell, y, x);
            }
        }
    }

    private void updateGrid() {
        gridPane.getChildren().clear();
        for (int x = 0; x < SimulationConfig.ISLAND_WIDTH; x++) {
            for (int y = 0; y < SimulationConfig.ISLAND_HEIGHT; y++) {
                Location location = island.getLocation(x, y);
                StackPane cell = new StackPane();
                cell.setPrefSize(CELL_SIZE, CELL_SIZE);

                Region background = new Region();
                background.setPrefSize(CELL_SIZE, CELL_SIZE);
                background.setStyle("-fx-background-color: #f0fff0; -fx-border-color: #aaaaaa;");
                cell.getChildren().add(background);

                if (!location.getPlants().isEmpty()) {
                    Label plantEmoji = new Label("🌿");
                    plantEmoji.setFont(Font.font("Segoe UI Emoji", 32)); // ← Tamaño de íconos
                    cell.getChildren().add(plantEmoji);
                }

                int shown = 0;
                for (Animal animal : location.getAnimals()) {
                    if (!animal.isAlive() || shown >= 3) continue;

                    String emoji = switch (animal.getClass().getSimpleName()) {
                        case "Rabbit" -> "🐇";
                        case "Wolf" -> "🐺";
                        case "Deer" -> "🦌";
                        case "Buffalo" -> "🐃";
                        case "Duck" -> "🦆";
                        case "Boar" -> "🐗";
                        case "Horse" -> "🐎";
                        case "Mouse" -> "🐁";
                        case "Goat" -> "🐐";
                        case "Sheep" -> "🐑";
                        case "Caterpillar" -> "🐛";
                        case "Fox" -> "🦊";
                        case "Bear" -> "🐻";
                        case "Boa" -> "🐍";
                        case "Eagle" -> "🦅";
                        default -> "❓";
                    };

                    Label emojiLabel = new Label(emoji);
                    emojiLabel.setFont(Font.font("Segoe UI Emoji", 32)); // ← Tamaño de íconos
                    cell.getChildren().add(emojiLabel);
                    shown++;
                }

                gridPane.add(cell, y, x);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
