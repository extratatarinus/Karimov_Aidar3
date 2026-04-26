public class StrategyExample {
    interface PaymentStrategy {
        void pay(int amount);
    }

    static class CardPayment implements PaymentStrategy {
        public void pay(int amount) {
            System.out.println("Оплата картой: " + amount + " руб.");
        }
    }

    static class QiwiPayment implements PaymentStrategy {
        public void pay(int amount) {
            System.out.println("Оплата через СБП: " + amount + " руб.");
        }
    }

    static class ShoppingCart {
        private PaymentStrategy strategy;
        void setStrategy(PaymentStrategy strategy) { this.strategy = strategy; }
        void checkout(int amount) {
            if (strategy == null) throw new IllegalStateException("Стратегия не выбрана");
            strategy.pay(amount);
        }
    }

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.setStrategy(new CardPayment());
        cart.checkout(1000);
        cart.setStrategy(new QiwiPayment());
        cart.checkout(500);
    }
}