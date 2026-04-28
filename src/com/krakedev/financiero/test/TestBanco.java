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
}
