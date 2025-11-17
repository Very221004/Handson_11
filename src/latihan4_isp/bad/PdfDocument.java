package latihan4_isp.bad;

public class PdfDocument implements Document {

    @Override
    public void read() {
        System.out.println("Reading PDF document...");
    }

    @Override
    public void edit() {
        System.out.println("ERROR: PDF cannot be edited!");
    }

    @Override
    public void print() {
        System.out.println("Printing PDF document...");
    }

    @Override
    public void calculate() {
        System.out.println("ERROR: PDF cannot perform calculations!");
    }

    @Override
    public void resize() {
        System.out.println("ERROR: PDF cannot be resized!");
    }
}
