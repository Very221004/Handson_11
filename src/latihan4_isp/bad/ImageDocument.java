package latihan4_isp.bad;

public class ImageDocument implements Document {

    @Override
    public void read() {
        System.out.println("Viewing image...");
    }

    @Override
    public void edit() {
        System.out.println("ERROR: Image cannot be edited like a document!");
    }

    @Override
    public void print() {
        System.out.println("ERROR: Image cannot be printed as a document!");
    }

    @Override
    public void calculate() {
        System.out.println("ERROR: Image cannot perform calculations!");
    }

    @Override
    public void resize() {
        System.out.println("Resizing image...");
    }
}
