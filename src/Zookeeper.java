public class Zookeeper {

    private String name;
    private int yearsOfExperience;
    private double salary;


    private static int totalZookeepers = 0;
    public static final double MIN_SALARY = 1000.0;


    public Zookeeper(String name, int yearsOfExperience, double salary) {
        this.name = name;
        this.yearsOfExperience = yearsOfExperience;
        this.salary = Math.max(salary, MIN_SALARY);
        totalZookeepers++;
    }

    public Zookeeper() {
        this("Unknown", 0, MIN_SALARY);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= MIN_SALARY) {
            this.salary = salary;
        }
    }

    public void feedAnimal(Animal animal) {
        System.out.println(name + " is feeding " + animal.getName() + "...");
        animal.eat();
    }

    public void giveRaise(double percent) {
        salary = salary + salary * percent / 100;
    }


    public boolean isMoreExperiencedThan(Zookeeper other) {
        return this.yearsOfExperience > other.yearsOfExperience;
    }

    public static int getTotalZookeepers() {
        return totalZookeepers;
    }

    @Override
    public String toString() {
        return "Zookeeper{name='" + name + "', experience=" + yearsOfExperience
                + " years, salary=" + salary + "}";
    }
}
