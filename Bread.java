package Bakery;

public class Bread {
    // Instance variables
    protected double flour;          // cups
    protected double water;          // cups
    protected double salt;           // tsp
    protected double sugar;          // tbsp
    protected double bakingPowder;   // tsp
    protected double yeast;          // tsp
    protected String breadName;
    protected String state;          // "baked" or "not baked"
    protected String recipe;

    // Default constructor
    public Bread() {
        this.flour = 2.0;
        this.water = 1.0;
        this.salt = 1.0;
        this.sugar = 1.0;
        this.bakingPowder = 1.0;
        this.yeast = 1.0;
        this.breadName = "Generic Bread";
        this.state = "not baked";
        this.recipe = "Mix ingredients, knead dough, and bake.";
    }

    // Constructor with all parameters
    public Bread(double flour, double water, double salt, double sugar,
                 double bakingPowder, double yeast, String breadName,
                 String state, String recipe) {
        this.flour = flour;
        this.water = water;
        this.salt = salt;
        this.sugar = sugar;
        this.bakingPowder = bakingPowder;
        this.yeast = yeast;
        this.breadName = breadName;
        this.state = state;
        this.recipe = recipe;
    }

    // Getters and setters
    public double getFlour() { return flour; }
    public void setFlour(double flour) { this.flour = flour; }

    public double getWater() { return water; }
    public void setWater(double water) { this.water = water; }

    public double getSalt() { return salt; }
    public void setSalt(double salt) { this.salt = salt; }

    public double getSugar() { return sugar; }
    public void setSugar(double sugar) { this.sugar = sugar; }

    public double getBakingPowder() { return bakingPowder; }
    public void setBakingPowder(double bakingPowder) { this.bakingPowder = bakingPowder; }

    public double getYeast() { return yeast; }
    public void setYeast(double yeast) { this.yeast = yeast; }

    public String getBreadName() { return breadName; }
    public void setBreadName(String breadName) { this.breadName = breadName; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getRecipe() { return recipe; }
    public void setRecipe(String recipe) { this.recipe = recipe; }

    // toString
    @Override
    public String toString() {
        return breadName + " [" + state + "]";
    }

    // bake method
    public void bake() {
        if (state.equals("baked")) {
            System.out.println("Can't bake, " + breadName + " is already baked.");
        } else {
            state = "baked";
            System.out.println("The " + breadName + " is baked now.");
        }
    }

    // getIngredients
    public String getIngredients() {
        return flour + " cups of flour\n" +
               water + " cups of water\n" +
               salt + " tsp of salt\n" +
               sugar + " tbsp of sugar\n" +
               bakingPowder + " tsp of baking powder\n" +
               yeast + " tsp of yeast\n";
    }
}
