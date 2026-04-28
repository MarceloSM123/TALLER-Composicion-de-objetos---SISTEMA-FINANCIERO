package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {
	private int ultimoCodigo = 1000;

    public Cuenta crearCuenta(Cliente cliente) {
        String codigoStr = String.valueOf(ultimoCodigo);
        ultimoCodigo++;
        Cuenta nuevaCuenta = new Cuenta(codigoStr);
        nuevaCuenta.setPropietario(cliente);
        nuevaCuenta.setTipo("A");
        return nuevaCuenta;
    }
}
