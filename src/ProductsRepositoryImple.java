import java.util.ArrayList;
import java.util.List;

public class ProductsRepositoryImple implements ProductsRepository {
    List<Products> products;

    ProductsRepositoryImple(List<Products> products) {
        this.products = products;
    }

    public List<Products> getProducts() {
        return products;
    }

    //Создать репозиторий для продукта который будет находить все продукты на которого будем находиться в определённых диапазоне а имени будет три числа
    @Override
    public List<Products> findProductMaxMinName(int min, int max) {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() > min && products.get(i).getPrice() < max) {
                String name = products.get(i).getName();
                int count = 0;
                for (int j = 0; j < name.length(); j++) {
                    if (Character.isDigit(name.charAt(j))) {
                        count++;
                    }
                }
                if (count == 3) {
                    result.add(products.get(i));
                }
            }
        }
        return result;
    }
//Создать метод который будет находить общее количество продуктов при половине которых есть его A и два числа

    @Override
    public int findProductCountFirstPartA() {
        int count = 0;
        for (int i = 0; i < products.size(); i++) {
            String FirstPart = products.get(i).getName().substring(0, products.get(i).getName().length() / 2);
            int countt = 0;
            for (int j = 0; j < FirstPart.length(); j++) {
                if (FirstPart.charAt(j) == 'a' || Character.isDigit(FirstPart.charAt(j))) {
                    countt++;
                }
            }
            if (countt == 2) {
                count++;
            }
        }
        return count;
    }

    //Создать метод который будет находить все продукты БУ и общие суммы при условии что эти продукты цена увеличится назначение переданной через аргумент
    @Override
    public int findProductBuTotalPrice(int price) {
        int total = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getBu() == true) {
                products.get(i).setPrice(products.get(i).getPrice() * price);
                total = total + products.get(i).getPrice();
            }
        }
        return total;
    }

    //Создать метод который будет переворачивать название продуктов при условии что в нём есть три цифры и возвращайте эти продукты
    @Override
    public List<Products> findReverseNameHaveCharacter3() {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            String reverse = products.get(i).getName();
            int count = 0;
            String empty = "";
            for (int j = reverse.length() - 1; j >= 0; j--) {
                empty = empty + reverse.charAt(j);
            }
            for (int j = 0; j < reverse.length(); j++) {
                if (Character.isDigit(reverse.charAt(j))) {
                    count++;
                }
            }
            if (count == 3) {
                products.get(i).setName(empty + count);
                result.add(products.get(i));
            }
        }
        return result;
    }

    //Создать метод который будет переворачивать название продуктов при условии что продукты имеет ты и более букв а и б а также больше трёх цифр в названии
    @Override
    public List<Products> findReverseNameThreeAandBmore() {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            String reverse = products.get(i).getName();
            int countName = 0;
            int countPr = 0;
            for (int j = reverse.length() - 1; j >= 0; j--) {
                if (reverse.charAt(j) == 'a' || reverse.charAt(j) == 'b') {
                    countName++;
                }
                if (Character.isDigit(reverse.charAt(j))) {
                    countPr++;
                }
            }
            if (countName == 3 && countPr > 3) {
                result.add(products.get(i));
            }
        }
        return result;
    }

    @Override
    public List<Products> findReversePriceIfinPrice() {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            String price = products.get(i).getPrice() + "";
            int count = 0;
            for (int j = 0; j < price.length(); j++) {
                if (Character.isDigit(price.charAt(j))) {
                    count++;
                }
            }
            if (count == 2) {
                String empty = "";
                for (int j = price.length() - 1; j >= 0; j--) {
                    empty = empty + price.charAt(j);
                }
                products.get(i).setPrice(Integer.parseInt(empty));
                result.add(products.get(i));
            }
        }
        return result;
    }
}