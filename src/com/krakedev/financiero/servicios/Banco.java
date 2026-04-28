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
    
    public boolean depositar(double monto, Cuenta cuenta) {
        if (monto > 0) {
            cuenta.setSaldoActual(cuenta.getSaldoActual() + monto);
            return true;
        }
        return false;
    }
    
    public boolean retirar(double monto, Cuenta cuenta) {
        if (monto > 0 && monto <= cuenta.getSaldoActual()) {
            cuenta.setSaldoActual(cuenta.getSaldoActual() - monto);
            return true;
        }
        return false;
    }
    
    public boolean transferir(Cuenta origen, Cuenta destino, double monto) {
        if (retirar(monto, origen)) {
            depositar(monto, destino);
            return true;
        }
        return false;
    }
}
