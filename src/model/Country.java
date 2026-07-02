package model;

public class Country {
    private final String name;
    private long population;
    private long infected;
    private long dead;

    public Country(String name, long population) {
        this.name = name;
        this.population = population;
    }

    public void increaseInfected (Long infected) {
        if (infected > 0) {
            this.infected += infected;
        }
    }

    public void increaseDead (Long dead) {
        if (dead > 0) {
            this.dead += dead;
        }
    }

    public String getName() {
        return name;
    }

    public long getPopulation() {
        return population;
    }

    public long getInfected() {
        return infected;
    }

    public long getDead() {
        return dead;
    }
}
