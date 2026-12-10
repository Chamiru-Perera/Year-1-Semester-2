public class PrintingSystem {

    static class Document {
        private String title;
        private String content;

        public Document(String title, String content) {
            this.title = title;
            this.content = content;
        }

        public void displayDocument() {
            System.out.println("Title: " + title);
            System.out.println("Content: " + content);
        }
    }

    static class Printer {

        public void printDocument(Document doc) {
            System.out.println("Printing document...");
            doc.displayDocument();
        }
    }

    public static void main(String[] args) {
        Document doc = new Document("My Report", "This is the content of the report.");
        Printer printer = new Printer();
        printer.printDocument(doc);
    }
}