class OverloadDemo {
    void multiply(int a, int b) {
        System.out.println("Product:" + (a * b));
    }

    void multiply(double a, double b) {
        System.out.println("Product:" + (a * b));
    }

    void multiply(String s, int count) {
        String out = "";
        for (int i = 0; i < count; i++) {
            out += s;
        }
        System.out.println("Repeated:" + out);
    }

    public static void main(String[] args) {
        OverloadDemo obj = new OverloadDemo();
        obj.multiply(6, 4);
        obj.multiply(2.5, 4.0);
        obj.multiply("Java", 3);
    }
}
