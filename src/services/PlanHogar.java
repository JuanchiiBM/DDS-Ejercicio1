package services;

import interfaces.Plan;

public class PlanHogar implements Plan {
    private final double tarifaBase = 100;

    @Override
    public double calcularMonto(int cantDispositivos) {
        return tarifaBase;
    }
}
