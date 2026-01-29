public class Cafe {
    public String name;
    public boolean isOpen;
    public int numberOfPastries;

    public static void main(String[] args) {
        Cafe cafe = new Cafe();
        Coffee blairCoffee = new Coffee(203, "Chocolate", false);
        blairCoffee.printInfo();
        Coffee myCoffee = new Coffee(250, "Matcha", true);
        myCoffee.printInfo();
    }


    public Cafe() {
        System.out.println("Hello World! Good luck on your exams!");
        name = "Coding Cafe";
        isOpen = false;
        numberOfPastries = 43;
        System.out.println("Welcome to " + name + "! It is " + isOpen + " that we are open. We have " + numberOfPastries + " pastries!");
        numberOfPastries = 67;
        System.out.println("Welcome to " + name + "! It is " + isOpen + " that we are open. We have " + numberOfPastries + " pastries!");
        randomBakeBatch();
        flavorOfTheDay("Pumpkin");
        countBeans();
        baristaChoice();


        starTriangle(7);
    }


    public void starTriangle(int size) {
        for (int x = 1; x <= size; x = x + 1) {
            for (int y = 1; y <= x; y = y + 1) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }





    public void randomBakeBatch() {
        int randomInt;
        randomInt = (int) (Math.random() * 15) + 12;
        System.out.println("We are baking " + randomInt + " pastries today!");
    }

    public void flavorOfTheDay(String flavor) {
        System.out.println("Today's special syrup flavor is " + flavor);
    }

    public void countBeans() {
        for (int x = 10; x < 20; x = x + 2) {
            System.out.println(x);
        }
        for (int x = 30; x < 151; x = x + 30) {
            System.out.println(x);
        }
        for (int x = 6; x > 0; x = x - 1) {
            System.out.print(x + ", ");
        }
    }

    public void baristaChoice() {
        int randomNum;
        randomNum = (int) (Math.random() * 101);
        if (randomNum < 25) {
            System.out.println("The barista recommends a caramel flavor latte.");
        } else if (randomNum >= 25 && randomNum < 50) {
            System.out.println("The barista recommends a vanilla flavor latte.");
        } else if (randomNum >= 50 && randomNum < 75) {
            System.out.println("The barista recommends a hazelnut flavor latte.");
        } else if (randomNum >= 75 && randomNum <= 100) {
            System.out.println("The barista recommends a pumpkin flavor latte.");
        }
    }
}








