package Bakery;

public class Main {
    public static void main(String[] args) {
        Bread sourdough = new SourdoughBread();
        Bread pastry = new Pastry();
        Bread muffin = new Muffin();
        Bread croissant = new Croissant();
        Bread baguette = new Baguette();

        Bread[] breads = {sourdough, pastry, muffin, croissant, baguette};

        for (Bread b : breads) {
            System.out.println("\n" + b.getBreadName() + " class testing");
            System.out.println("\nIngredients of " + b.getBreadName() + " are:\n" + b.getIngredients());
            System.out.println("A recipe of " + b.getBreadName() + ":\n" + b.getRecipe());
            b.bake();
            b.bake(); // try baking again
        }
    }
}