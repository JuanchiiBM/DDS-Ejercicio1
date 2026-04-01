package services;

import interfaces.Plan;

public class PlanCorporativo implements Plan {
    private final double tarifaPersonalizada;
    private final double descuento;

    public PlanCorporativo(double tarifaPersonalizada, double descuento) {
        this.tarifaPersonalizada = tarifaPersonalizada;
        this.descuento = descuento;
    }

    @Override
    public double calcularMonto(int cantDispositivos) {
        return tarifaPersonalizada - descuento;
    }
}
