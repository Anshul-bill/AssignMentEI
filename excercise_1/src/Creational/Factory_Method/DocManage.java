package Creational.Factory_Method;

interface Document {
    void open();
    void save();
}

class Report implements Document {
    public void open() { System.out.println("Opening Report document..."); }
    public void save() { System.out.println("Saving Report document..."); }
}

class Invoice implements Document {
    public void open() { System.out.println("Opening Invoice document..."); }
    public void save() { System.out.println("Saving Invoice document..."); }
}

abstract class DocumentFactory {
    public abstract Document createDocument();
    
    public void manageDocument() {
        Document doc = createDocument();
        doc.open();
        doc.save();
    }
}

class ReportFactory extends DocumentFactory {
    public Document createDocument() {
        return new Report();
    }
}

class InvoiceFactory extends DocumentFactory {
    public Document createDocument() {
        return new Invoice();
    }
}

public class DocManage {
    public static void main(String[] args) {
        DocumentFactory reportFactory = new ReportFactory();
        System.out.println("--- Managing a Report ---");
        reportFactory.manageDocument();

        DocumentFactory invoiceFactory = new InvoiceFactory();
        System.out.println("\n--- Managing an Invoice ---");
        invoiceFactory.manageDocument();
    }
}

