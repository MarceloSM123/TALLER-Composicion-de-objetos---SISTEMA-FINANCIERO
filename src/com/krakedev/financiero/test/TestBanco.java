package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBanco {
	private Banco banco;
    private Cliente cliente;
    private Cuenta cuenta;

    @BeforeEach
    public void setUp() {
        banco = new Banco();
        cliente = new Cliente("123456789", "Andres", "Perez");
        cuenta = banco.crearCuenta(cliente);
    }

    @Test
    public void testCrearCuenta() {
        Cliente nuevoCliente = new Cliente("987654321", "Maria", "Lopez");
        Cuenta nuevaCuenta = banco.crearCuenta(nuevoCliente);

        assertNotNull(nuevaCuenta);
        assertEquals("1001", nuevaCuenta.getId());
        assertEquals("A", nuevaCuenta.getTipo());
        assertEquals(0, nuevaCuenta.getSaldoActual());
        assertEquals(nuevoCliente, nuevaCuenta.getPropietario());
    }
    
    @Test
    public void testDepositarExitoso() {
        boolean resultado = banco.depositar(500, cuenta);
        assertTrue(resultado);
        assertEquals(500, cuenta.getSaldoActual());
    }
    
    @Test
    public void testRetirarExitoso() {
        banco.depositar(1000, cuenta);
        boolean resultado = banco.retirar(300, cuenta);
        assertTrue(resultado);
        assertEquals(700, cuenta.getSaldoActual());
    }

    
    @Test
    public void testRetirarSaldoInsuficiente() {
        boolean resultado = banco.retirar(500, cuenta);
        assertFalse(resultado);
        assertEquals(0, cuenta.getSaldoActual());
    }
    
    @Test
    public void testTransferirExitoso() {
        Cuenta cuentaDestino = banco.crearCuenta(cliente);
        banco.depositar(1000, cuenta);

        boolean resultado = banco.transferir(cuenta, cuentaDestino, 400);
        assertTrue(resultado);
        assertEquals(600, cuenta.getSaldoActual());
        assertEquals(400, cuentaDestino.getSaldoActual());
    }

    // Prueba transferencia fallida
    @Test
    public void testTransferirFallido() {
        Cuenta cuentaDestino = banco.crearCuenta(cliente);
        boolean resultado = banco.transferir(cuenta, cuentaDestino, 500);
        assertFalse(resultado);
        assertEquals(0, cuenta.getSaldoActual());
        assertEquals(0, cuentaDestino.getSaldoActual());
    }
}
