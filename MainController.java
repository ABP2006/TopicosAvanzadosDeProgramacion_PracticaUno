package com.example.proyectouno.controller;

import com.example.proyectouno.model.RunningModel;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Circle;

public class MainController {

    @FXML private TextField txtPeso;
    @FXML private TextField txtKilosPerder;
    @FXML private TextField txtMinutos;
    @FXML private Slider sliderVelocidad;
    @FXML private Label lblVelocidad;
    @FXML private Label lblObjetivo;
    @FXML private Label lblKcalTotal;
    @FXML private Label lblKcalHora;
    @FXML private Label lblHorasTotales;
    @FXML private GridPane gridSesiones;
    @FXML private ImageView imgFoto;

    private final int[] duraciones = {30, 45, 60, 75, 90, 120};

    @FXML
    public void initialize() {
        sliderVelocidad.valueProperty().addListener((obs, oldVal, newVal) -> {
            int vel = newVal.intValue();
            lblVelocidad.setText("Velocidad de carrera: " + vel + " km/h (" + getPace(vel) + "/km)");
        });

        // Foto circular ← aquí adentro, no afuera
        imgFoto.setClip(new Circle(50, 50, 50));
    }

    @FXML
    public void calcular() {
        try {
            double peso = Double.parseDouble(txtPeso.getText());
            double kilosPerder = Double.parseDouble(txtKilosPerder.getText());
            double velocidad = sliderVelocidad.getValue();
            double minutos = Double.parseDouble(txtMinutos.getText());

            RunningModel model = new RunningModel(peso, kilosPerder, velocidad, minutos);

            lblObjetivo.setText(kilosPerder + " kg");
            lblKcalTotal.setText(String.format("%.1fk", model.getCaloriasTotales() / 1000));
            lblKcalHora.setText(String.format("%.0f", model.getKcalPorHora()));
            lblHorasTotales.setText(String.format("%.1fh", model.getHorasTotales()));

            gridSesiones.getChildren().clear();
            int col = 0, row = 0;
            for (int dur : duraciones) {
                int sesiones = model.getSesionesPorDuracion(dur);
                double km = model.getKmPorSesion(dur);
                double kcal = model.getKcalPorSesion(dur);

                VBox card = crearTarjetaSesion(dur, sesiones, km, kcal);
                gridSesiones.add(card, col, row);
                col++;
                if (col == 3) { col = 0; row++; }
            }

            // Sesión personalizada según minutos del usuario
            int sesionesPersonalizadas = model.getSesionesPorDuracion(minutos);
            double kmPersonalizados = model.getKmPorSesion(minutos);
            double kcalPersonalizados = model.getKcalPorSesion(minutos);

            VBox cardPersonalizada = crearTarjetaSesion((int) minutos, sesionesPersonalizadas, kmPersonalizados, kcalPersonalizados);
            cardPersonalizada.getStyleClass().add("session-card-highlight");

            // Agregar debajo de las 6 tarjetas como fila extra centrada
            HBox contenedorPersonalizado = new HBox(cardPersonalizada);
            contenedorPersonalizado.setAlignment(javafx.geometry.Pos.CENTER);
            HBox.setHgrow(cardPersonalizada, Priority.ALWAYS);
            cardPersonalizada.setMaxWidth(Double.MAX_VALUE);
            gridSesiones.add(contenedorPersonalizado, 0, 2, 3, 1);

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Datos inválidos");
            alert.setContentText("Por favor ingresa valores numéricos válidos.");
            alert.showAndWait();
        }
    }

    private VBox crearTarjetaSesion(int duracion, int sesiones, double km, double kcal) {
        String titulo = duracion < 60
                ? duracion + " min"
                : (duracion / 60) + "h" + (duracion % 60 != 0 ? duracion % 60 : "");

        Label lblTitulo = new Label(titulo);
        lblTitulo.getStyleClass().add("session-duration");

        Label lblSesiones = new Label(String.valueOf(sesiones));
        lblSesiones.getStyleClass().add("session-number");

        Label lblTag = new Label("SESIONES");
        lblTag.getStyleClass().add("session-label");

        Label lblDetalle = new Label(String.format("%.0f km - %.0f kcal", km, kcal));
        lblDetalle.getStyleClass().add("session-detail");

        VBox card = new VBox(5, lblTitulo, lblSesiones, lblTag, lblDetalle);
        card.getStyleClass().add("session-card");
        card.setAlignment(javafx.geometry.Pos.CENTER);
        card.setMaxWidth(Double.MAX_VALUE);
        GridPane.setFillWidth(card, true);
        return card;
    }

    private String getPace(int velocidad) {
        int segundosPorKm = (int) (3600.0 / velocidad);
        int min = segundosPorKm / 60;
        int seg = segundosPorKm % 60;
        return min + "'" + String.format("%02d", seg) + "\"";
    }
}