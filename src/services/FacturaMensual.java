package services;

import dtos.CalcularMontoDTO;

public class FacturaMensual {
    public double calcularMonto(CalcularMontoDTO dto) {
        return dto.plan.calcularMonto(dto.cantDispositivos);
    }
}
