public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name, String species, int energy, double size) {
        this.name = (name == null || name.isBlank()) ? "microbe" : name;
        this.species = (species == null || species.isBlank()) ? "unknown" : species;
        this.energy = (energy >= 0 && energy <= 100) ? energy : 50;
        this.size = (size >= 0.5 && size <= 10.0) ? size : 1.0;
        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }
    public String getName() {
        return name;
    }
    public String getSpecies() {
        return species;
    }
    public int getEnergy() {
        return energy;
    }
    public double getSize() {
        return size;
    }
    public int getGeneration() {
        return generation;
    }
    public boolean isAlive(){
        return alive;
    }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }
    public boolean setSize(double size) {
        if (!(size >= 0.5 && size <= 10.0)) {
            return false;
        }
        this.size = size;
        return true;
    }
    public boolean eat(int food) {
        if (!(alive || food <= 0)) {
            return false;
        }
        if (food > 100 - energy) {
            energy = 100;
        }
        else {
            energy = energy + food;
        }
        return true;
    }
    public int metabolism() {
        return(int) Math.ceil(size * 3);
    }
    public void live() {
        if (!alive) {
            return;
        }
        energy = energy - metabolism();
        if(energy <= 0) {
            energy = 0;
            alive = false;
        }
    }
    public boolean canDivide() {
        return alive && energy >=80;
    }
    public Microbe divide() {
        if (!canDivide()) {
            return null;
        }
        int kidEnergy = energy / 2;
        energy = kidEnergy;
        int nextGeneration = generation + 1;
        Microbe daughter = new Microbe(name + "-g" + nextGeneration, species,  kidEnergy, size);
        daughter.generation = nextGeneration;
        return daughter;
    }
    public String toString() {
        String status = alive ? "alive" : "dead";
        return name + ", " + species + ", generation: " + generation + ", energy: " + energy + ", size: " + size + ", " + status;
    }
}