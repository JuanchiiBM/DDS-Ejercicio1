package services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void planHogarFunciona() {
        PlanHogar plan = new PlanHogar();
        Cliente cliente = new Cliente(plan, 3);

        double resultado = cliente.verCuotaDelMes();

        assertEquals(100.0, resultado);
    }

    @Test
    void planComercialFunciona() {
        PlanComercial plan = new PlanComercial(10.0);
        Cliente cliente = new Cliente(plan, 5);

        double resultado = cliente.verCuotaDelMes();

        assertEquals(150.0, resultado); // 100 + 10*5
    }

    @Test
    void planCorporativoFunciona() {
        PlanCorporativo planCocaCola = new PlanCorporativo(150, 15);
        Cliente cliente = new Cliente(planCocaCola, 5);

        double resultado = cliente.verCuotaDelMes();

        assertEquals(135.0, resultado);
    }
}