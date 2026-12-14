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

    //Создать метод который будет возвращать количество продуктов с отрицательной ценой и в имени которых есть три цифры
    @Override
    public int findCountProductNegativePriceNameThree() {
        int count = 0;
        int countP = 0;
        for (int i = 0; i < products.size(); i++) {
            int countN = 0;
            if (products.get(i).getPrice() < 0) {
                countP++;
            }
            String name = products.get(i).getName();
            for (int j = 0; j < name.length(); j++) {
                if (Character.isDigit(name.charAt(j))) {
                    countN++;
                }
            }
            if (countN == 3) {
                count++;
            }
        }
        return count + countP;
    }

    //Создать метод который будет искать все продукты чья цена будет четной и ставить эту цену вместо каждой буквы А и Б
    @Override
    public List<Products> findProductPriceNameAB() {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            int price = products.get(i).getPrice();
            if (price % 2 == 0) {
                String name = products.get(i).getName();
                String empty = "";
                for (int j = 0; j < name.length(); j++) {
                    if (name.charAt(j) == 'a' || name.charAt(j) == 'b') {
                        empty = empty + price;
                    } else {
                        empty = empty + name.charAt(j);
                    }
                }
                products.get(i).setName(empty);
                result.add(products.get(i));
            }
        }
        return result;
    }
//Создать метод который будет находить самый дорогой продукт и перевернуть эту цену наоборот при условия что в имени есть три цифры и Болле

    @Override
    public List<Products> findMaxProductPriceReverseNameThreeCharacter() {
        List<Products> result = new ArrayList<>();
        Products maxPrice = null;
        int max = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() > max) {
                max = products.get(i).getPrice();
                maxPrice = products.get(i);
            }

            String name = products.get(i).getName();
            int count = 0;
            for (int j = 0; j < name.length(); j++) {
                if (Character.isDigit(name.charAt(j))) {
                    count++;
                }
            }
            if (count == 3) {
                String price = maxPrice.getPrice() + "";
                String empty = "";
                for (int j = price.length() - 1; j >= 0; j--) {
                    empty = empty + price.charAt(j);
                }
                products.get(i).setName(empty);
                result.add(products.get(i));
            }
        }
        return result;
    }

    //    Создать метод который будет искать среднее значение всех прдуктов в которых. название есть три цифр
    @Override
    public int findAveragePriceNameThree() {
        int total = 0;
        int amount = 0;
        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getName();
            int count = 0;
            for (int j = 0; j < name.length(); j++) {
                if (Character.isDigit(name.charAt(j))) {
                    count++;
                }
            }
            if (count == 3) {
                total = total + products.get(i).getPrice();
                amount++;
            }
        }
        return total / amount;
    }

    @Override
    public int findTotalPriceProductPriceIvent() {
        int total = 0;
        int amount = 0;
        for (int i = 0; i < products.size(); i++) {
            String price = products.get(i).getPrice() + "";
            for (int j = 0; j < price.length(); j++) {
                if (Character.isDigit(price.charAt(j))) {
                    amount++;
                }
            }
            if (amount % 2 == 0) {
                total = total + products.get(i).getPrice();
            }
        }
        return total;
    }

    //Первый метод будет возвращать продукт по айди  при этом его цена будет перевёрнута удалены все нули
    @Override
    public List<Products> findIdPriceReverseDeleteZero(int id) {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                String price = products.get(i).getPrice() + "";
                String empty = "";
                for (int j = price.length() - 1; j >= 0; j--) {
                    if (price.charAt(j) != '0') {
                        empty = empty + price.charAt(j);
                    }
                }
                products.get(i).setPrice(Integer.parseInt(empty));
                result.add(products.get(i));
            }
        }
        return result;
    }

    //Метод который будет возвращать все продукты по определённому диапазону и увеличить price назначение переданные через аргумент из каких продуктов нет выкидывать исключения
    @Override
    public List<Products> findMaxMinAddPrice(int min, int max, int price) {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() > min && products.get(i).getPrice() < max) {
                products.get(i).setPrice(products.get(i).getPrice() * price);
                result.add(products.get(i));
            }

        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Products not found " + min + ", " + max);
        }
        return result;
    }

    //    Создать метод который будет находить общую сумму всех продуктов чья цена
//    будет содержать три нуля в любом месте а в названии будет три или более цифр
    @Override
    public int findTotalPriceProductPriceHaveThreeZero() {
        int total = 0;
        for (int i = 0; i < products.size(); i++) {
            int countN = 0;
            String name = products.get(i).getName();
            for (int j = 0; j < name.length(); j++) {
                if (Character.isDigit(name.charAt(j))) {
                    countN++;
                }
            }
            int countP = 0;
            String price = products.get(i).getPrice() + "";
            for (int j = 0; j < price.length(); j++) {
                if (price.charAt(j) == '0') {
                    countP++;
                }
            }

            if (countN == 3 && countP == 3) {
                total = total + products.get(i).getPrice();
            }
        }
        return total;
    }
//    Создать метку который будет находить количество продуктов название первой половине которого есть четное количество цифр и возвращать это значения

    @Override
    public int findAmountProductNameFirstPartHaveEven() {
        int amount = 0;
        for (int i = 0; i < products.size(); i++) {
            String firstPart = products.get(i).getName().substring(0, products.get(i).getName().length() / 2);
            int countF = 0;
            for (int j = 0; j < firstPart.length(); j++) {
                if (Character.isDigit(firstPart.charAt(j))) {
                    countF++;
                }
            }
            if (countF % 2 == 0) {
                amount++;
            }
        }
        return amount;
    }

    @Override
    public List<Products> findByFirstLast(String first, String last) {
        List<Products> products1 = new ArrayList<>();
        for (Products products2 : products) {
            if (products2.getName().startsWith(first) && products2.getName().endsWith(last)) {
                products1.add(products2);
            }
        }
        if (products1.isEmpty()) {
            throw new IllegalArgumentException("Products not found with " + first + " - " + last);
        }
        return products1;
    }
}