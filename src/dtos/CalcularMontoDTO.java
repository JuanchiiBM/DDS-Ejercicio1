package dtos;

import interfaces.Plan;

public class CalcularMontoDTO {
    public final Plan plan;
    public final int cantDispositivos;

    public CalcularMontoDTO(Plan plan, int cantDispositivos) {
        this.plan = plan;
        this.cantDispositivos = cantDispositivos;
    }
}
