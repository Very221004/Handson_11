package latihan4_isp.good;

public class SpreadsheetDocumentGood implements Readable, Editable, Printable, Calculable {

    @Override
    public void read() {
        System.out.println("Reading Spreadsheet...");
    }

    @Override
    public void edit() {
        System.out.println("Editing Spreadsheet...");
    }

    @Override
    public void print() {
        System.out.println("Printing Spreadsheet...");
    }

    @Override
    public void calculate() {
        System.out.println("Calculating Spreadsheet formulas...");
    }
}
