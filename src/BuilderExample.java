public class BuilderExample {
    static class Computer {
        private final String cpu;
        private final int ram;
        private final String graphics;

        private Computer(Builder builder) {
            this.cpu = builder.cpu;
            this.ram = builder.ram;
            this.graphics = builder.graphics;
        }

        @Override
        public String toString() {
            return "Computer [cpu=" + cpu + ", ram=" + ram + "GB, graphics=" + graphics + "]";
        }

        static class Builder {
            private final String cpu;
            private final int ram;
            private String graphics = "интегрированная";

            public Builder(String cpu, int ram) {
                if (cpu == null || cpu.isEmpty()) throw new IllegalArgumentException("CPU обязателен");
                if (ram <= 0) throw new IllegalArgumentException("RAM должен быть > 0");
                this.cpu = cpu;
                this.ram = ram;
            }

            public Builder graphics(String graphics) {
                this.graphics = graphics;
                return this;
            }

            public Computer build() {
                return new Computer(this);
            }
        }
    }

    public static void main(String[] args) {
        Computer pc = new Computer.Builder("Intel i7", 16)
                .graphics("NVIDIA RTX 3060")
                .build();
        System.out.println(pc);
    }
}