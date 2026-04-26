public class ChainExample {
    static abstract class Handler {
        protected Handler next;
        public Handler setNext(Handler next) { this.next = next; return next; }
        public abstract void handle(String request);
        protected void passNext(String request) {
            if (next != null) next.handle(request);
        }
    }

    static class AuthHandler extends Handler {
        public void handle(String request) {
            if (request.contains("auth")) {
                System.out.println("Аутентификация пройдена");
            } else {
                passNext(request);
            }
        }
    }

    static class LogHandler extends Handler {
        public void handle(String request) {
            System.out.println("Логирование запроса: " + request);
            passNext(request);
        }
    }

    public static void main(String[] args) {
        Handler chain = new AuthHandler();
        chain.setNext(new LogHandler());
        chain.handle("auth data");
        chain.handle("any request");
    }
}