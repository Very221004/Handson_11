package latihan4_isp;

import latihan4_isp.bad.Document;
import latihan4_isp.bad.PdfDocument;
import latihan4_isp.bad.WordDocument;
import latihan4_isp.bad.ImageDocument;

import latihan4_isp.good.Readable;
import latihan4_isp.good.Editable;
import latihan4_isp.good.Printable;
import latihan4_isp.good.Calculable;
import latihan4_isp.good.Resizable;

import latihan4_isp.good.PdfDocumentGood;
import latihan4_isp.good.WordDocumentGood;
import latihan4_isp.good.SpreadsheetDocumentGood;
import latihan4_isp.good.ImageDocumentGood;

public class ISPPractice {
    public static void main(String[] args) {

        System.out.println("=== BAD PRACTICE: Melanggar ISP ===\n");

        Document badPdf = new PdfDocument();
        Document badWord = new WordDocument();
        Document badImage = new ImageDocument();

        System.out.println("Testing PdfDocument (BAD):");
        badPdf.read();
        badPdf.print();
        badPdf.edit();
        badPdf.calculate();
        badPdf.resize();

        System.out.println("\nTesting ImageDocument (BAD):");
        badImage.read();
        badImage.resize();
        badImage.print();
        badImage.edit();
        badImage.calculate();

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("Interface terlalu besar (FAT interface):");
        System.out.println("1. Semua class dipaksa implement method yang tidak digunakan");
        System.out.println("2. Banyak method kosong");
        System.out.println("3. Client bingung: tidak semua dokumen punya fitur yang sama");
        System.out.println("4. Sulit di-maintain, melanggar ISP");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n=== GOOD PRACTICE: Mengikuti ISP ===\n");

        Readable goodPdfRead = new PdfDocumentGood();
        Printable goodPdfPrint = new PdfDocumentGood();

        Readable goodWordRead = new WordDocumentGood();
        Editable goodWordEdit = new WordDocumentGood();
        Printable goodWordPrint = new WordDocumentGood();

        Readable goodSheetRead = new SpreadsheetDocumentGood();
        Editable goodSheetEdit = new SpreadsheetDocumentGood();
        Printable goodSheetPrint = new SpreadsheetDocumentGood();
        Calculable goodSheetCalc = new SpreadsheetDocumentGood();

        Readable goodImageRead = new ImageDocumentGood();
        Resizable goodImageResize = new ImageDocumentGood();

        System.out.println("Testing PdfDocumentGood (GOOD):");
        goodPdfRead.read();
        goodPdfPrint.print();

        System.out.println("\nTesting WordDocumentGood (GOOD):");
        goodWordRead.read();
        goodWordEdit.edit();
        goodWordPrint.print();

        System.out.println("\nTesting SpreadsheetDocumentGood (GOOD):");
        goodSheetRead.read();
        goodSheetEdit.edit();
        goodSheetPrint.print();
        goodSheetCalc.calculate();

        System.out.println("\nTesting ImageDocumentGood (GOOD):");
        goodImageRead.read();
        goodImageResize.resize();

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Tidak ada lagi FAT interface");
        System.out.println("✓ Setiap class hanya implement method yang dibutuhkan");
        System.out.println("✓ Client code lebih aman & jelas");
        System.out.println("✓ Mudah ditambah fitur baru tanpa mengganggu class lain");
    }
}
