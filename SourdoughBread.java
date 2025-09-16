package Bakery;

public class SourdoughBread extends Bread {
    private double sourdoughStarter; // cups

    // Default constructor
    public SourdoughBread() {
        super(5.0, 1.5, 2.5, 0, 0, 1.0,
              "Sourdough Bread", "not baked", "");
        this.sourdoughStarter = 1.0;
        this.recipe = "1. Mix flour, water, salt, yeast, and starter.\n"
                    + "2. Make the dough.\n"
                    + "3. Bulk rise.\n"
                    + "4. Stretch and fold.\n"
                    + "5. Cut and shape dough.\n"
                    + "6. Second rise.\n"
                    + "7. Preheat oven to 450°F.\n"
                    + "8. Bake at 400°F for 20 mins.\n"
                    + "9. Cool before eating.";
    }

    // Constructor
    public SourdoughBread(double flour, double water, double salt, double yeast, double starter) {
        super(flour, water, salt, 0, 0, yeast,
              "Sourdough Bread", "not baked", "");
        this.sourdoughStarter = starter;
    }

    // Getter and Setter
    public double getSourdoughStarter() { return sourdoughStarter; }
    public void setSourdoughStarter(double sourdoughStarter) { this.sourdoughStarter = sourdoughStarter; }

    @Override
    public String getIngredients() {
        return super.getIngredients() +
               sourdoughStarter + " cup of ripe sourdough starter\n";
    }
}
