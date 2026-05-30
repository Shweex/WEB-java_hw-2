package ua.goit.web.hw2.model;

public class ProjectPrice {

    private int id;
    private long price;

    public ProjectPrice() {
    }

    public ProjectPrice(int id, long price) {
        this.id = id;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ProjectPrice{id=" + id + ", price=" + price + '}';
    }
}
