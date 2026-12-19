import java.util.ArrayList;

public class Zoo {


    private String name;
    private String city;
    private ArrayList<Animal> animals;
    private ArrayList<Zookeeper> zookeepers;

    private static int totalZoos = 0;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new ArrayList<>();
        this.zookeepers = new ArrayList<>();
        totalZoos++;
    }

    public Zoo() {
        this("Unnamed Zoo", "Unknown");
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    public ArrayList<Zookeeper> getZookeepers() {
        return zookeepers;
    }


    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void addZookeeper(Zookeeper zookeeper) {
        zookeepers.add(zookeeper);
    }

    public int getAnimalCount() {
        return animals.size();
    }

    public void printAllAnimals() {
        System.out.println("Animals in " + name + ":");
        for (Animal a : animals) {
            System.out.println("  " + a);
        }
    }

    public void printAllZookeepers() {
        System.out.println("Zookeepers in " + name + ":");
        for (Zookeeper z : zookeepers) {
            System.out.println("  " + z);
        }
    }

    public Animal findOldestAnimal() {
        if (animals.isEmpty()) {
            return null;
        }
        Animal oldest = animals.get(0);
        for (Animal a : animals) {
            if (a.isOlderThan(oldest)) {
                oldest = a;
            }
        }
        return oldest;
    }

    public void feedAllAnimals(Zookeeper zookeeper) {
        for (Animal a : animals) {
            if (a.isHungry()) {
                zookeeper.feedAnimal(a);
            }
        }
    }

    public boolean hasMoreAnimalsThan(Zoo other) {
        return this.getAnimalCount() > other.getAnimalCount();
    }

    public static int getTotalZoos() {
        return totalZoos;
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', animals="
                + animals.size() + ", zookeepers=" + zookeepers.size() + "}";
    }
}
