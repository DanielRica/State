package com.example.state;
import com.example.state.Controllers.ViajeController;
import com.example.state.EstadoFinalizado;
import javafx.scene.paint.Color;

class EstadoEnViaje implements IEstadoViaje {
        public void configurar(ViajeController viaje) {
            viaje.getLblEstado().setText("En camino a tu destino");
            viaje.getLblDescripcion().setText("Tu conductor es un experto, estas en buenas manos.");
            viaje.getBtnAccion().setText("VER DETALLES");
            viaje.getStateCircle().setFill(Color.web("#00b894"));
            viaje.getStateEmoji().setText("🚗");
        }
        public void siguiente(ViajeController viaje) {
            viaje.setEstado(new EstadoFinalizado());
        }
    }
