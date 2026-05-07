package com.example.state;

import com.example.state.Controllers.ViajeController;
import javafx.scene.paint.Color;

class EstadoFinalizado implements IEstadoViaje {
    public void configurar(ViajeController viaje) {
        viaje.getLblEstado().setText("¡Llegamos a tu destino!");
        viaje.getLblDescripcion().setText("El pago se ha procesado exitosamente.");
        viaje.getBtnAccion().setText("NUEVO VIAJE");
        viaje.getStateCircle().setFill(Color.web("#6c5ce7"));
        viaje.getStateEmoji().setText("🏁");
    }
    public void siguiente(ViajeController viaje) {
        viaje.setEstado(new EstadoEsperando());
    }
}
