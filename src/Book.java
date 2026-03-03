


public class Book {


    private int id;
    private int price;
    private String name;
    // private variables which can only be accessed inside Book class

    public Book (int id, int price, String name) {

        this.id = id;
        this.price = price;
        this.name = name;

    }
    public Book (String name, int price) {

        this.name = name;
        this.price = price;
    }
    // Above two blocks are called as constructors


    

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    // These methods get everything and set everything
}



