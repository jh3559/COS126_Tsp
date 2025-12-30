public class Tour {

    // keep track of where the linked list starts
    private Node start;

    // Nested class Node used in the linked list.
    private class Node {
        // the point
        private Point p;
        // indicating the next pt
        private Node next;

        // constructor with a Point argument (to make the four point tour
        // constructor easier to organize)
        private Node(Point pt) {
            p = pt;
        }

        // general (null) constructor
        private Node() {
            p = null;
        }
    }

    // creates an empty tour
    public Tour() {
        start = null;
    }

    // creates the 4-point tour a->b->c->d->a (for debugging)
    public Tour(Point a, Point b, Point c, Point d) {
        Node nodea = new Node(a);
        Node nodeb = new Node(b);
        Node nodec = new Node(c);
        Node noded = new Node(d);
        start = nodea;
        nodea.next = nodeb;
        nodeb.next = nodec;
        nodec.next = noded;
        noded.next = start;
    }

    // returns the number of points in this tour
    public int size() {
        // corner case when empty
        if (start == null) return 0;

        // looping through all, increment count for each node
        Node node = start;
        int count = 0;
        do {
            count++;
            node = node.next;
        } while (node != start);
        return count;
    }

    // returns the length of this tour
    public double length() {
        // corner case for 0 or 1 points (avoiding size() for better performance)
        if (start == null || start.next == start) return 0.0;

        // looping through all and add the distance between one node and the next
        Node node = start;
        double length = 0.0;
        do {
            length += node.p.distanceTo(node.next.p);
            node = node.next;
        } while (node != start);
        return length;
    }

    // returns a string representation of this tour
    public String toString() {
        // corner case when empty
        if (start == null) return "";

        // looping through all and append them to string
        StringBuilder result = new StringBuilder();
        Node node = start;
        do {
            result.append(node.p.toString() + "\n");
            node = node.next;
        } while (node != start);
        return result.toString();
    }


    // draws this tour to standard drawing
    public void draw() {
        // corner case when empty
        if (start == null) return;

        // draw lines between one node and the next
        Node node = start;
        do {
            node.p.drawTo(node.next.p);
            node = node.next;
        } while (node != start);
    }

    // inserts p using the nearest neighbor heuristic
    public void insertNearest(Point p) {
        // corner case when empty
        if (start == null) {
            start = new Node(p);
            start.next = start;
        }

        // looping through all, record the nearest node as 'target', then insert
        else {
            Node node = start;
            double distance = Double.POSITIVE_INFINITY;
            Node target = new Node();
            do {
                if (node.p.distanceTo(p) < distance) {
                    distance = node.p.distanceTo(p);
                    target = node;
                }
                node = node.next;
            } while (node != start);
            Node newpt = new Node(p);
            newpt.next = target.next;
            target.next = newpt;
        }
    }

    // inserts p using the smallest increase heuristic
    public void insertSmallest(Point p) {
        // corner case when empty
        if (start == null) {
            start = new Node(p);
            start.next = start;
        }

        // looping through all, record the shortest increase node as 'target',
        // then insert
        else {
            Node node = start;
            Node target = new Node();
            double difference = Double.POSITIVE_INFINITY; // extra distance added
            do {
                double newdiff = node.p.distanceTo(p) + node.next.p.distanceTo(p) -
                        node.p.distanceTo(node.next.p);
                if (newdiff < difference) {
                    difference = newdiff;
                    target = node;
                }
                node = node.next;
            } while (node != start);
            Node newpt = new Node(p);
            newpt.next = target.next;
            target.next = newpt;
        }
    }

    // tests this class by directly calling all constructors and instance methods
    public static void main(String[] args) {
        // define 4 points that are the corners of a tour
        Point a = new Point(100.0, 100.0);
        Point b = new Point(500.0, 100.0);
        Point c = new Point(500.0, 500.0);
        Point d = new Point(100.0, 500.0);

        // create the tour a -> b -> c -> d -> a
        Tour testTour1 = new Tour(a, b, c, d);

        // print the size to standard output
        StdOut.printf("Test #1 - check size - should be %d\n", 4);
        StdOut.printf("**** Number of points is %d\n", testTour1.size());
        StdOut.printf("Test #2 - check length - should be %.2f\n", 1600.00);
        StdOut.printf("************ length is %.2f\n", testTour1.length());
        StdOut.println("Test #3 - check toString");
        StdOut.println(testTour1);
        StdOut.println("Test #4 - check draw");
        StdDraw.setXscale(0, 600);
        StdDraw.setYscale(0, 600);
        testTour1.draw();
        StdOut.print("Pause - press the enter key to continue");
        StdIn.readChar();
        StdOut.println("Test #5 - check empty tour");
        Tour testTour2 = new Tour();
        StdOut.printf("          - check size - should be %d\n", 0);
        StdOut.printf("          *** size is %d\n", testTour2.size());
        StdOut.printf("          - check length - should be %.2f\n", 0.0);
        StdOut.printf("          *** length is %.2f\n", testTour2.length());
        StdOut.println("         - check toString - should be empty");
        StdOut.println(testTour2);
        StdOut.println("         - check draw");
        StdDraw.clear();
        testTour2.draw();
        StdOut.println("Test #6 - InsertNearest and InsertSmallest");
        testTour1.insertSmallest(new Point(450.0, 450.0));
        testTour1.insertNearest(new Point(200.0, 200.0));
        StdDraw.setXscale(0, 600);
        StdDraw.setYscale(0, 600);
        testTour1.draw();
    }
}
