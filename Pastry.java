package Bakery;

public class Pastry extends Bread {
    private double butter; // tbsp
    private double milk;   // cups

    public Pastry() {
        super(2.5, 1.0, 0.5, 2.0, 1.0, 0,
              "Pastry", "not baked", "");
        this.butter = 4.0;
        this.milk = 1.0;
        this.recipe = "1. Mix flour, butter, sugar, and milk.\n"
                    + "2. Roll dough and shape into pastries.\n"
                    + "3. Bake at 375°F until golden brown.\n"
                    + "4. Cool before serving.";
    }

    public Pastry(double flour, double water, double sugar, double butter, double milk) {
        super(flour, water, 0.5, sugar, 1.0, 0,
              "Pastry", "not baked", "");
        this.butter = butter;
        this.milk = milk;
    }

    public double getButter() { return butter; }
    public void setButter(double butter) { this.butter = butter; }

    public double getMilk() { return milk; }
    public void setMilk(double milk) { this.milk = milk; }

    @Override
    public String getIngredients() {
        return super.getIngredients() +
               butter + " tbsp of butter\n" +
               milk + " cups of milk\n";
    }
}
