package Bakery;

public class Croissant extends Bread {
    private double butterLayers;

    public Croissant() {
        super(3.0, 1.0, 1.0, 1.0, 0, 1.0,
              "Croissant", "not baked", "");
        this.butterLayers = 10.0;
        this.recipe = "1. Make dough with butter layers.\n"
                    + "2. Fold and roll multiple times.\n"
                    + "3. Cut into triangles and roll into croissants.\n"
                    + "4. Bake at 375°F until golden.";
    }

    @Override
    public String getIngredients() {
        return super.getIngredients() +
               butterLayers + " butter layers (folded)\n";
    }
}