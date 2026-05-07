package com.example.state.Controllers;

import com.example.state.IEstadoViaje;
import com.example.state.EstadoEsperando;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;

public class ViajeController {

    @FXML private Label lblEstado, lblDescripcion, stateEmoji;
    @FXML private Button btnAccion;
    @FXML private Circle stateCircle;

    private IEstadoViaje estadoActual;

    @FXML
    public void initialize() {
        setEstado(new EstadoEsperando());
    }

    @FXML
    private void asignar() {
        estadoActual.siguiente(this);
    }

    public void setEstado(IEstadoViaje nuevoEstado) {
        this.estadoActual = nuevoEstado;
        this.estadoActual.configurar(this);
    }

    public Label getLblEstado() { return lblEstado; }
    public Label getLblDescripcion() { return lblDescripcion; }
    public Label getStateEmoji() { return stateEmoji; }
    public Button getBtnAccion() { return btnAccion; }
    public Circle getStateCircle() { return stateCircle; }
}