public class Books {
    private Integer id;
    private String name;
    private int price;
    private String genre;
    private int page;

    Books(Integer id, String name, int price, String genre, int page) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.genre = genre;
        this.page = page;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String getGenre() {
        return genre;
    }

    public int getPage() {
        return page;
    }

    @Override
    public String toString() {
        return "Books{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", genre='" + genre + '\'' +
                ", page=" + page +
                '}';
    }
}
