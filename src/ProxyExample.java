public class ProxyExample {
    interface Database {
        void query(String sql);
    }

    static class RealDatabase implements Database {
        public void query(String sql) {
            System.out.println("Выполнение запроса: " + sql);
        }
    }

    static class SecurityProxy implements Database {
        private final Database realDb = new RealDatabase();
        private final String userRole;

        SecurityProxy(String userRole) { this.userRole = userRole; }

        public void query(String sql) {
            if (!"admin".equals(userRole)) {
                throw new SecurityException("Доступ запрещён для роли " + userRole);
            }
            realDb.query(sql);
        }
    }

    public static void main(String[] args) {
        Database db = new SecurityProxy("user");
        try {
            db.query("DROP TABLE users");
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }
        db = new SecurityProxy("admin");
        db.query("SELECT * FROM users");
    }
}