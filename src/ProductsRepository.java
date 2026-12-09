import java.util.List;

public interface ProductsRepository {
    //    Создать репозиторий для продукта который будет находить все продукты на которого будем находиться в определённых диапазоне а имени будет три числа
    List<Products> findProductMaxMinName(int min, int max);

    //    Создать метод который будет находить общее количество продуктов при половине которых есть его A и два числа
    int findProductCountFirstPartA();

    //    Создать метод который будет находить все продукты БУ и общие суммы при условии что эти продукты цена увеличится назначение переданной через аргумент
    int findProductBuTotalPrice(int price);

    //    Создать метод который будет переворачивать название продуктов при условии что в нём есть три цифры и возвращайте эти продукты
    List<Products> findReverseNameHaveCharacter3();

    //    Создать метод который будет переворачивать название продуктов при условии что продукты имеет ты и более букв а и б а также больше трёх цифр в названии
    List<Products> findReverseNameThreeAandBmore();

    List<Products> findReversePriceIfinPrice();

}
