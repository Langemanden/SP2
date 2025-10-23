import java.util.ArrayList;
import java.util.List;

class Author {
    private String name;
    private List<Title> titles = new ArrayList<>();

    public Author(String name) {
        this.name = name;
    }

    public void addTitle(Title title) {
        titles.add(title);
    }

    /** Summerer royalty for alle titler */
    public double calculateTotalPay() {
        double sum = 0.0;
        for (Title t : titles) {
            sum += t.calculateRoyalties();
        }
        return sum;
    }

    public String getName() { return name; }
    public List<Title> getTitles() { return titles; }
}
