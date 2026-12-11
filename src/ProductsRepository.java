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

    //    Создать метод который будет возвращать количество продуктов с отрицательной ценой и в имени которых есть три цифры
    int findCountProductNegativePriceNameThree();

    //    Создать метод который будет искать все продукты чья цена будет четной и ставить эту цену вместо каждой буквы А и Б
    List<Products> findProductPriceNameAB();

    //Создать метод который будет находить самый дорогой продукт и перевернуть эту цену наоборот при условия что в имени есть три цифры и Болле
    List<Products> findMaxProductPriceReverseNameThreeCharacter();
//    Создать метод который будет искать среднее значение всех прдуктов в которых. название есть три цифр
    int findAveragePriceNameThree();

    int findTotalPriceProductPriceIvent();
}
