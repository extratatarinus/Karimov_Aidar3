public class AdapterExample {
    interface USB {
        void connectWithUsb();
    }

    static class PS2Keyboard {
        void connectWithPs2() { System.out.println("Подключена клавиатура PS/2"); }
    }

    static class PS2ToUSBAdapter implements USB {
        private final PS2Keyboard keyboard;
        PS2ToUSBAdapter(PS2Keyboard keyboard) { this.keyboard = keyboard; }
        public void connectWithUsb() { keyboard.connectWithPs2(); }
    }

    public static void main(String[] args) {
        PS2Keyboard oldKeyboard = new PS2Keyboard();
        USB adapter = new PS2ToUSBAdapter(oldKeyboard);
        adapter.connectWithUsb();
    }
}