package latihan4_isp.good;

public class WordDocumentGood implements Readable, Editable, Printable {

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
}
