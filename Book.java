class Book {

    String isbn;
    String title;
    String author;
    boolean isAvailable;

    public Book(String t){
        title = t;
    }

    public String getIsbn(){
        return isbn;
    }

    public String getAuthor(){
        return author;
    }

    public String getTitle(){
        return title;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void setIsAvailable(boolean b){
        isAvailable = b;
    }

}