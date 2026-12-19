public class Main {

    public static void main(String[] args) {

        Animal lion = new Animal("Arystan", "Lion", 8);
        Animal tiger = new Animal("Qaplan", "Tiger", 5);
        Animal lion2 = new Animal("Aqbota", "Lion", 10);
        Animal giraffe = new Animal("Zhanar", "Giraffe", 7);
        Animal monkey = new Animal("Samal", "Monkey", 3);
        Animal elephant = new Animal();

        elephant.setName("Dana");
        elephant.setSpecies("Elephant");
        elephant.setAge(15);

        Animal camel = new Animal("Bota", "Camel", 6);
        Animal horse = new Animal("Tulpar", "Horse", 9);
        Animal bear = new Animal("Qara", "Bear", 12);
        Animal zebra = new Animal("Balpan", "Zebra", 4);

        Zookeeper aibek = new Zookeeper("Aibek", 10, 2500.0);
        Zookeeper aigul = new Zookeeper("Aigul", 3, 1800.0);
        Zookeeper dauren = new Zookeeper("Dauren", 1, 500.0);
        Zookeeper madina = new Zookeeper("Madina", 5, 2000.0);

        Zoo zoo1 = new Zoo("Astana Zoo", "Astana");
        Zoo zoo2 = new Zoo("Almaty Zoo", "Almaty");

        zoo1.addAnimal(lion);
        zoo1.addAnimal(tiger);
        zoo1.addAnimal(lion2);
        zoo1.addAnimal(giraffe);
        zoo1.addAnimal(monkey);
        zoo1.addAnimal(elephant);
        zoo1.addZookeeper(aibek);
        zoo1.addZookeeper(aigul);

        zoo2.addAnimal(camel);
        zoo2.addAnimal(horse);
        zoo2.addAnimal(bear);
        zoo2.addAnimal(zebra);
        zoo2.addZookeeper(dauren);
        zoo2.addZookeeper(madina);

        System.out.println("=== Zoos ===");
        System.out.println(zoo1);
        System.out.println(zoo2);

        System.out.println();
        zoo1.printAllAnimals();
        System.out.println();
        zoo1.printAllZookeepers();

        System.out.println();
        zoo2.printAllAnimals();
        System.out.println();
        zoo2.printAllZookeepers();

        System.out.println();
        System.out.println("=== Feeding in " + zoo1.getName() + " ===");
        zoo1.feedAllAnimals(aibek);

        System.out.println();
        System.out.println("=== Feeding in " + zoo2.getName() + " ===");
        zoo2.feedAllAnimals(madina);

        System.out.println();
        System.out.println("=== Giving a raise to Aigul (10%) ===");
        aigul.giveRaise(10);
        System.out.println(aigul);

        System.out.println();
        System.out.println("=== Comparisons ===");
        System.out.println("Is " + lion.getName() + " older than " + tiger.getName() + "? "
                + lion.isOlderThan(tiger));
        System.out.println("Are " + lion.getName() + " and " + lion2.getName() + " the same species? "
                + lion.isSameSpecies(lion2));
        System.out.println("Are " + lion.getName() + " and " + tiger.getName() + " the same species? "
                + lion.isSameSpecies(tiger));
        System.out.println("Is " + aibek.getName() + " more experienced than " + aigul.getName() + "? "
                + aibek.isMoreExperiencedThan(aigul));
        System.out.println("Is " + dauren.getName() + " more experienced than " + madina.getName() + "? "
                + dauren.isMoreExperiencedThan(madina));
        System.out.println("Does " + zoo1.getName() + " have more animals than "
                + zoo2.getName() + "? " + zoo1.hasMoreAnimalsThan(zoo2));
        System.out.println("Oldest animal in " + zoo1.getName() + ": "
                + zoo1.findOldestAnimal().getName());
        System.out.println("Oldest animal in " + zoo2.getName() + ": "
                + zoo2.findOldestAnimal().getName());

        System.out.println();
        System.out.println("=== Statistics (static) ===");
        System.out.println("Total animals created: " + Animal.getTotalAnimals());
        System.out.println("Total zookeepers created: " + Zookeeper.getTotalZookeepers());
        System.out.println("Total zoos created: " + Zoo.getTotalZoos());
        System.out.println("Minimum salary: " + Zookeeper.MIN_SALARY);
    }
}
