package com.example.state;

import com.example.state.Controllers.ViajeController;

public interface IEstadoViaje {

    public void configurar(ViajeController context);
    public void siguiente(ViajeController context);

}
