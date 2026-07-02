package model;

public class Virus {
    private String name;
    private int evolutionPoints;
    private int infectivity;
    private int lethality;

    public Virus(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getEvolutionPoints() {
        return evolutionPoints;
    }

    public void increaseEvolutionPoints(int evolutionPoints) {
        if (evolutionPoints > 0) {
            this.evolutionPoints += evolutionPoints;
        }
    }

    public int getInfectivity() {
        return infectivity;
    }

    public void increaseInfectivity(int infectivity) {
        if (infectivity > 0) {
            this.infectivity += infectivity;
        }
    }

    public int getLethality() {
        return lethality;
    }

    public void increaseLethality(int lethality) {
        if (lethality > 0) {
            this.lethality += lethality;
        }
    }
}
