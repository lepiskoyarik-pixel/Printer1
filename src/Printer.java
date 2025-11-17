public interface Printer {
    void print(Message message);

   class Message {
        private final String text;
        private final String author;
        public Message(String text, String author) {
            this.text = text;
            this.author = author;
        }
        public String getText() {
            return text;
        }
        public String Author() {
            return author;
        }

       public String getAutor() {
           return null;
       }
   }
}