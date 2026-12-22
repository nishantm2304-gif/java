class Room {

    int length, breadth, area;

    Room(int l, int b) {
        length = l;
        breadth = b;
        area = length * breadth;
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area);
    }

    public static void main(String args[]) {

        Room r = new Room(10, 5);

        r.display();
    }
}