package latihan4_isp.bad;

public class WordDocument implements Document {

    @Override
    public void read() {
        System.out.println("Reading Word document...");
    }

    @Override
    public void edit() {
        System.out.println("Editing Word document...");
    }

    @Override
    public void print() {
        System.out.println("Printing Word document...");
    }

    @Override
    public void calculate() {
        System.out.println("ERROR: Word cannot calculate!");
    }

    @Override
    public void resize() {
        System.out.println("ERROR: Word cannot be resized!");
    }
}
