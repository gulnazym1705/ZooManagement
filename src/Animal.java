public class Animal {

    private String name;
    private String species;
    private int age;
    private boolean hungry;

    private static int totalAnimals = 0;

    public Animal(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.hungry = true;
        totalAnimals++;
    }

    public Animal() {
        this("Unknown", "Unknown", 0);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public boolean isHungry() {
        return hungry;
    }

    public void setHungry(boolean hungry) {
        this.hungry = hungry;
    }


    public void eat() {
        hungry = false;
        System.out.println(name + " the " + species + " is eating.");
    }

    public boolean isOlderThan(Animal other) {
        return this.age > other.age;
    }

    public boolean isSameSpecies(Animal other) {
        return this.species.equals(other.species);
    }

    public static int getTotalAnimals() {
        return totalAnimals;
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', species='" + species
                + "', age=" + age + ", hungry=" + hungry + "}";
    }
}
