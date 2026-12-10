public class PrintingManagementSystem {

    interface Printable {
        void printDetails();
    }

    static class Report implements Printable {
        private String title;

        public Report(String title) {
            this.title = title;
        }

        @Override
        public void printDetails() {
            System.out.println("Report Title: " + title);
        }
    }

    static class Invoice implements Printable {
        private String invoiceId;

        public Invoice(String invoiceId) {
            this.invoiceId = invoiceId;
        }

        @Override
        public void printDetails() {
            System.out.println("Invoice ID: " + invoiceId);
        }
    }

    public static void main(String[] args) {

        Printable[] items = new Printable[4];
        items[0] = new Report("Annual Financial Report");
        items[1] = new Report("Employee Performance Report");
        items[2] = new Invoice("INV001");
        items[3] = new Invoice("INV002");

        for (Printable item : items) {
            item.printDetails();
            System.out.println();
        }
    }
}