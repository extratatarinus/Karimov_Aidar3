public class DecoratorExample {
    interface Coffee {
        String getDescription();
        double cost();
    }

    static class SimpleCoffee implements Coffee {
        public String getDescription() { return "Простой кофе"; }
        public double cost() { return 100.0; }
    }

    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee decorated;
        CoffeeDecorator(Coffee decorated) { this.decorated = decorated; }
    }

    static class MilkDecorator extends CoffeeDecorator {
        MilkDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return decorated.getDescription() + ", молоко"; }
        public double cost() { return decorated.cost() + 20.0; }
    }

    static class SugarDecorator extends CoffeeDecorator {
        SugarDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return decorated.getDescription() + ", сахар"; }
        public double cost() { return decorated.cost() + 5.0; }
    }

    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription() + " = " + coffee.cost() + " руб.");
    }
}