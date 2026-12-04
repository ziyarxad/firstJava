public class Game {
    private Integer id;
    private String name;
    private int price;
    private int age;
    Game(Integer id, String name, int price, int age){
        this.id=id;
        this.name=name;
        this.price=price;
        this.age=age;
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

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", age=" + age +
                '}';
    }
}
