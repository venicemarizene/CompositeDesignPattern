public class RestoApp {
    public static void main(String[] args) {

        MenuItem classicBurger = new MenuItem("Classic Burger", 250.00);
        MenuItem largeFries = new MenuItem("Large Fries", 85.00);
        MenuItem rootBeer = new MenuItem("Root Beer", 60.00);

        MenuCategory barkadaSoloMeal = new MenuCategory("BARKADA SOLO MEAL");
        barkadaSoloMeal.add(classicBurger);
        barkadaSoloMeal.add(largeFries);
        barkadaSoloMeal.add(rootBeer);

        MenuItem vanillaSundae = new MenuItem("Vanilla Sundae", 45.00);

        MenuCategory mainMenu = new MenuCategory("MAIN MENU");
        mainMenu.add(barkadaSoloMeal);
        mainMenu.add(vanillaSundae);

        mainMenu.print();

        System.out.println("===========================================");
        System.out.printf("Total Menu Value: ₱%.2f%n", mainMenu.getPrice());
    }
}