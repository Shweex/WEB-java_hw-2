package ua.goit.web.hw2.model;

public class LongestProject {

    private int id;
    private int monthCount;

    public LongestProject() {
    }

    public LongestProject(int id, int monthCount) {
        this.id = id;
        this.monthCount = monthCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMonthCount() {
        return monthCount;
    }

    public void setMonthCount(int monthCount) {
        this.monthCount = monthCount;
    }

    @Override
    public String toString() {
        return "LongestProject{id=" + id + ", monthCount=" + monthCount + '}';
    }
}
