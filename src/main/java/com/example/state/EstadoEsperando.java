package com.example.state;

import com.example.state.Controllers.ViajeController;
import javafx.scene.paint.Color;

public class EstadoEsperando implements IEstadoViaje {
        public void configurar(ViajeController viaje) {
            viaje.getLblEstado().setText("¿A dónde vamos?");
            viaje.getLblDescripcion().setText("Toca el botón para buscar un conductor cercano.");
            viaje.getBtnAccion().setText("SOLICITAR VEHICULO");
            viaje.getStateCircle().setFill(Color.web("#0984e3"));
            viaje.getStateEmoji().setText("📍");
        }
        public void siguiente(ViajeController viaje){
            viaje.setEstado(new EstadoAsignado());
        }
}
