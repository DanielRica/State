package com.example.state;

import com.example.state.Controllers.ViajeController;
import javafx.scene.paint.Color;

public class EstadoAsignado implements IEstadoViaje {

    public void configurar(ViajeController viaje) {
        viaje.getLblEstado().setText("Buscando conductor...");
        viaje.getLblDescripcion().setText("Estamos conectando con los vehículos más cercanos.");
        viaje.getBtnAccion().setText("Entendido");
        viaje.getStateCircle().setFill(Color.web("#fdcb6e"));
        viaje.getStateEmoji().setText("🔍");
    }
    public void siguiente(ViajeController viaje){
        viaje.setEstado(new EstadoEnViaje());
    }
}
