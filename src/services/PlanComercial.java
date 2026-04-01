package services;

import interfaces.Plan;

public class PlanComercial implements Plan {
    private final double tarifaBase = 100;
    private final double adicionalPorDispositivo;

    public PlanComercial(double adicionalPorDispositivo) {
        this.adicionalPorDispositivo = adicionalPorDispositivo;
    }

    @Override
    public double calcularMonto(int cantDispositivos) {
        return tarifaBase + adicionalPorDispositivo * cantDispositivos;
    }
}
