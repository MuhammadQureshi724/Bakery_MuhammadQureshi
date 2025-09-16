package Bakery;

	public class Muffin extends Bread {
	    private double eggs;

	    public Muffin() {
	        super(2.0, 1.0, 0.5, 3.0, 1.0, 0,
	              "Muffin", "not baked", "");
	        this.eggs = 2.0;
	        this.recipe = "1. Mix flour, sugar, baking powder, eggs, and milk.\n"
	                    + "2. Pour into muffin tins.\n"
	                    + "3. Bake at 350°F for 20 minutes.\n"
	                    + "4. Cool and serve.";
	    }

	    @Override
	    public String getIngredients() {
	        return super.getIngredients() +
	               eggs + " eggs\n";
	    }
	}


