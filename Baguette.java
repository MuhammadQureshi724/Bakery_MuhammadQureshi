package Bakery;

public class Baguette extends Bread {
    private double oliveOil;

    public Baguette() {
        super(4.0, 1.5, 2.0, 0, 0, 1.0,
              "Baguette", "not baked", "");
        this.oliveOil = 1.0;
        this.recipe = "1. Mix flour, water, yeast, salt, and olive oil.\n"
                    + "2. Shape into long baguettes.\n"
                    + "3. Bake at 425°F until crisp.";
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() +
               oliveOil + " tbsp of olive oil\n";
    }
}