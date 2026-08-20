package br.pucpr.planet;

import br.pucpr.table.TableData;
import java.util.ArrayList;

public class PlanetsTableData implements TableData {

    private ArrayList<Planet> planets;

    public PlanetsTableData(ArrayList<Planet> planets) {
        this.planets = planets;
    }

    @Override
    public String[] getHeaders() {
        return new String[]{
                "Nome",
                "Diâmetro",
                "Dist. sol (km)",
                "Dist. sol (ua)",
                "Tipo"
        };
    }

    @Override
    public String[][] getData() {
        String[][] data = new String[planets.size()][5];

        for (int i = 0; i < planets.size(); i++) {
            Planet planet = planets.get(i);

            String name = planet.name();

            if (name == null || name.isEmpty()) {
                name = "NÃO INFORMADO";
            }

            String type = switch (planet.type()) {
                case ROCK -> "Rochoso";
                case GAS -> "Gasoso";
                case ICE -> "Gelado";
                case DWARF -> "Anão";
            };

            data[i][0] = name;
            data[i][1] = String.format("%.1f", planet.diameterKm());
            data[i][2] = String.format("%,d", planet.sunDistanceKm());
            data[i][3] = String.format("%.2f", Planet.kmToAu(planet.sunDistanceKm()));
            data[i][4] = type;
        }

        return data;
    }
}