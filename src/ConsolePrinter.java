public class ConsolePrinter implements Printer{


    @Override
    public void print(Message message) {

        String author = message.getAutor();
        String text = message.getText();
        if (author == null && text == null) {
            Printer anonPrinter = new Printer(){
                public void print(Message message) {
                    System.out.println("Processing empty message from anonymous user...");
                }
            };
           anonPrinter.print(null);
        }else if (author == null) {
            System.out.println("An anonymous user sent a message:"+ text);
        }else if (text == null) {
            System.out.println("User" + author + " sent a message:"+ text);
        }
    }
}
