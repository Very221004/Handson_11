package latihan4_isp.good;

public class ImageDocumentGood implements Readable, Resizable {

    @Override
    public void read() {
        System.out.println("Viewing image...");
    }

    @Override
    public void resize() {
        System.out.println("Resizing image...");
    }
}
