public class Main {
    public static void main(String[] args) {
        Block primitiva = new Block(9);
        System.out.println(primitiva);
        Ticket t = new Ticket(8);
        System.out.println(t.toString());
        t.printUsedNumbers();
    }
}
