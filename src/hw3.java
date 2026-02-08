public class hw3 {
//    public interface IPrinter
//    {
//        void Print(string content);
//        void Scan(string content);
//        void Fax(string content);
//    }
//
//    public class AllInOnePrinter : IPrinter
//    {
//        public void Print(string content)
//        {
//            Console.WriteLine("Printing: " + content);
//        }
//
//        public void Scan(string content)
//        {
//            Console.WriteLine("Scanning: " + content);
//        }
//
//        public void Fax(string content)
//        {
//            Console.WriteLine("Faxing: " + content);
//        }
//    }
//
//    public class BasicPrinter : IPrinter
//    {
//        public void Print(string content)
//        {
//            Console.WriteLine("Printing: " + content);
//        }
//
//        public void Scan(string content)
//        {
//            throw new NotImplementedException();
//        }
//
//        public void Fax(string content)
//        {
//            throw new NotImplementedException();
//        }
//    }

//    interface IPrinter {
//        void print(String content);
//        void scan(String content);
//        void fax(String content);
//    }
//
//    class AllInOnePrinter implements IPrinter {
//
//        public void print(String content) {
//            System.out.println("Printing: " + content);
//        }
//
//        public void scan(String content) {
//            System.out.println("Scanning: " + content);
//        }
//
//        public void fax(String content) {
//            System.out.println("Faxing: " + content);
//        }
//    }
//
//    class BasicPrinter implements IPrinter {
//
//        public void print(String content) {
//            System.out.println("Printing: " + content);
//        }
//
//        public void scan(String content) {
//            throw new UnsupportedOperationException();
//        }
//
//        public void fax(String content) {
//            throw new UnsupportedOperationException();
//        }
//    }

    interface Printer {
        void print(String content);
    }

    interface Scanner {
        void scan(String content);
    }

    interface Fax {
        void fax(String content);
    }

    class AllInOnePrinter implements Printer, Scanner, Fax {

        public void print(String content) {
            System.out.println("Printing: " + content);
        }

        public void scan(String content) {
            System.out.println("Scanning: " + content);
        }

        public void fax(String content) {
            System.out.println("Faxing: " + content);
        }
    }

    class BasicPrinter implements Printer {

        public void print(String content) {
            System.out.println("Printing: " + content);
        }
    }

}
