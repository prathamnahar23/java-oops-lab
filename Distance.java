class Distance {
    int feet;
    int inches;

    Distance(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    void display() {
        System.out.println(feet + " feet " + inches + " inches");
    }

    static Distance add(Distance d1, Distance d2) {
        int totalFeet = d1.feet + d2.feet;
        int totalInches = d1.inches + d2.inches;
        totalFeet += totalInches / 12;
        totalInches = totalInches % 12;
        return new Distance(totalFeet, totalInches);
    }

    public static void main(String[] args) {
        Distance d1 = new Distance(5, 9);
        Distance d2 = new Distance(4, 10);
        Distance res = add(d1, d2);
        res.display();
    }
}
