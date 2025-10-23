public class menutester {
    public static void main(String[] args) {
       Menu maincourse = new Menu();
       maincourse.display();
       System.out.println("----------------------------------------");
       Menu dessert = new Menu("Cheesecake ", 25000, 235);
       dessert.display();
       System.out.println("-----------------------------------------");
       Menu beverages = new Menu("Ice cold lattle ", 20000, 150);
       beverages.display();
       System.out.println("-----------------------------------------");
      sidedish desserts = new sidedish("icecream ",1000.0,60,"large ", "desert");
      desserts.print();
      System.out.println("-------------------------------------------");
      desert cremebrulee = new desert("creme brulee ", 500000, 130,"very sweet", "sprinkles", "large","desert");
     cremebrulee.print();
    }
}


