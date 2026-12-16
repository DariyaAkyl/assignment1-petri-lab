public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if(condition) {
            passed++;
            System.out.println("PASS: " + name);
        }
        else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
    public static void main(String[] args) {
        testNormalCases();
        testBoundaryCases();
        testInvalidCases();

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }

    private static void testNormalCases() {
        Microbe m = new Microbe("Penny", "Ameoba", 60, 1.5);
        check("microbe starts ok", m.getName().equals("Penny") && m.getSpecies().equals("Ameoba") && m.getEnergy() == 60 && m.getSize() == 1.5 && m.getGeneration() == 1 && m.isAlive());

        check("eating adds energy", m.eat(20) && m.getEnergy() == 80);

        Microbe daughter = m.divide();
        check("divide splits energy and creates next generation", daughter != null && m.getEnergy()==40 && daughter.getEnergy() == 40 && daughter.getGeneration() == 2 && daughter.getName().equals("Penny-g2") && daughter.getSpecies().equals("Ameoba") && daughter.getSize() == 1.5);

        PetriDish dish = new PetriDish("Amazing-world", 5);
        check("dish adds and counts alive for valid microbes", dish.add(m) && dish.add(daughter) && dish.getCount() == 2 && dish.countAlive() ==2);
    }

    private static void testBoundaryCases() {
        Microbe zeroEnergy = new Microbe("Hero", "Mold", 0, 1.0);
        check("zero energy stays alive before live()", zeroEnergy.getEnergy() == 0 && zeroEnergy.isAlive());

        zeroEnergy.live();
        check("zero energy dies on live()", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);

        Microbe eightyEnergy = new Microbe ("Eighty", "Virus", 80, 3.0);
        check("canDivide is true at energy 80", eightyEnergy.canDivide());

        Microbe minSize = new Microbe("Ant", "Fungi", 50, 0.5);
        Microbe maxSize = new Microbe("T-rex", "Fungi", 50, 10.0);
        check("boundary sizes 0.5 and 10.0 are accepted", minSize.getSize() == 0.5 && maxSize.getSize() == 10.0);

        PetriDish smallDish = new PetriDish("Small", 1);
        Microbe divider = new Microbe("Mom", "Coccus", 90, 1.0);
        smallDish.add(divider);
        int added = smallDish.tick();
        check("full dish drops baby microbe and keeps energy halved", added == 0 && divider.getEnergy() == 43 && smallDish.getCount() == 1);
    }

    private static void testInvalidCases() {
        Microbe badGuy = new Microbe ("   ", null, 500, -3.5);
        check("bad inputs get default values", badGuy.getName().equals("microbe") && badGuy.getSpecies().equals("unknown") && badGuy.getEnergy() == 50 && badGuy.getSize() == 1.0);

        check("setName and setSize reject blank/invalid/nan values", !badGuy.setName(" ") && !badGuy.setName(null) && !badGuy.setSize(0.4) && !badGuy.setSize(10.1) && !badGuy.setSize(Double.NaN) && badGuy.getName().equals("microbe") && badGuy.getSize() == 1.0);

        check("eat rejects negative food and prevents int overflow", !badGuy.eat(0) && !badGuy.eat(-10) && badGuy.eat(Integer.MAX_VALUE) && badGuy.getEnergy() == 100);

        PetriDish badDish = new PetriDish("", 0);
        check("bad dish values use defaults", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && !badDish.add(null) && badDish.get(99) == null);
    }
}
