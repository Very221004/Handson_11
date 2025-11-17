package latihan4_isp.good;

public class PdfDocumentGood implements Readable, Printable {

    @Override
    public void read() {
        System.out.println("Reading PDF document...");
    }

    @Override
    public void print() {
        System.out.println("Printing PDF document...");
    }
}
