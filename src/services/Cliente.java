package services;

import dtos.CalcularMontoDTO;
import interfaces.Plan;

public class Cliente {
    private final int cantDispositivos;
    private final Plan plan;

    public Cliente(Plan plan, int cantDispositivos) {
        this.plan = plan;
        this.cantDispositivos = cantDispositivos;
    }

    public double verCuotaDelMes() {
        CalcularMontoDTO dto = new CalcularMontoDTO(this.plan, this.cantDispositivos);
        FacturaMensual facturaMensual = new FacturaMensual();

        return facturaMensual.calcularMonto(dto);
    }
}
