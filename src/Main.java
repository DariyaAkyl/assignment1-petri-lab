public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Elmore dish", 15);

        Microbe invalidMicrobe = new Microbe(" ", "E.coli", 500, -3);
        System.out.println("Invalid microbe check: " + invalidMicrobe);

        Microbe gumball = new Microbe("Gumball", "Amoeba", 30, 4.0);
        Microbe darwin = new Microbe("Darwin", "Amoeba", 85, 1.0);
        Microbe anais = new Microbe("Anais", "Amoeba", 40, 3.0);
        Microbe richard = new Microbe("Richard", "E.coli", 90, 2.0);
        Microbe nicole = new Microbe("Nicole", "E.coli", 55, 1.5);

        dish.add(gumball);
        dish.add(darwin);
        dish.add(anais);
        dish.add(richard);
        dish.add(nicole);

        System.out.println("Initial state:");
        dish.printReport();

        for (int t = 1; t <= 9; t++) {
            if (t == 1 || t == 2 || t == 5 || t ==6) {
                dish.feedAll(15);
            }
            int babies = dish.tick();
            System.out.println("Tick " + t + "-> new babies: " + babies);

            if (t ==6 || t == 9) {
                int removed = dish.removeDead();
                System.out.println("Removed dead microbes: " + removed);
            }
            dish.printReport();
        }
        System.out.println("FINAL SUMMARY:");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.2f%n", dish.averageEnergy());
    }
}