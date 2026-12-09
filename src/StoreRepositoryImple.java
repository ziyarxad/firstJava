import java.util.ArrayList;
import java.util.List;

public class StoreRepositoryImple implements StoreRepository {
    List<Store> stores = new ArrayList<>();

    StoreRepositoryImple(List<Store> stores) {
        this.stores = stores;
    }

    public List<Store> stores() {
        return stores;
    }
//    Создать метод который будет обрабатывать продукты таким образом чтобы избавиться от всех цифр в его названии

    @Override
    public List<Store> findProductDelete() {
        List<Store> result = new ArrayList<>();
        for (int i = 0; i < stores.size(); i++) {
            String price = stores.get(i).getName();
            String empty = "";
            for (int j = 0; j < price.length(); j++) {
                if (Character.isDigit(price.charAt(j))) {
                    empty = empty + "";
                } else {
                    empty = empty + price.charAt(j);
                }
            }
            stores.get(i).setName(empty);
            result.add(stores.get(i));
        }
        return result;
    }

    //    Создать метод который будет обрабатывать продукты таким образом чтобы делать каждую первую часть каждого названия продукта через –
    @Override
    public List<Store> findProductFirst() {
        List<Store> result = new ArrayList<>();
        for (int i = 0; i < stores.size(); i++) {
            String first = stores.get(i).getName().substring(0, stores.get(i).getName().length() / 2);
            String last = stores.get(i).getName().substring(stores.get(i).getName().length() / 2);
            String empty = "";
            for (int j = 0; j < first.length(); j++) {
                empty = empty + first.charAt(j) + "-";
            }
            stores.get(i).setName(empty + last);
            result.add(stores.get(i));

        }
        return result;

    }
//    Создать меток который будет обрабатывать продукты таким образом чтобы переворачивать первую половину продукта название а вторую половину делать через – это всё возвращать качестве продукта

    @Override
    public List<Store> findFirstLastPart() {
        List<Store> result = new ArrayList<>();
        for (int i = 0; i < stores.size(); i++) {
            String firstP = stores.get(i).getName().substring(0, stores.get(i).getName().length() / 2);
            String lastP = stores.get(i).getName().substring(stores.get(i).getName().length() / 2);
            String empty = "";
            for (int j = firstP.length() - 1; j >= 0; j--) {
                empty = empty + firstP.charAt(j);
            }
            for (int j = 0; j < lastP.length(); j++) {
                empty = empty + lastP.charAt(j) + "-";
            }
            stores.get(i).setName(empty);
            result.add(stores.get(i));
        }
        return result;
    }
//    Создать метод который будет обрабатывать продукты таким образом чтобы заменять каждую букву б и Ц в названии продукта на длину название этого продукта

    @Override
    public List<Store> findProductBCName() {
        List<Store> result = new ArrayList<>();
        for (int i = 0; i < stores.size(); i++) {
            String name = stores.get(i).getName();
            String empty = "";
            for (int j = 0; j < name.length(); j++) {
                if (name.charAt(j) == 'a' || name.charAt(j) == 'b') {
                    empty = empty + name.length();

                } else {
                    empty = empty + name.charAt(j);
                }
            }
            stores.get(i).setName(empty);
            result.add(stores.get(i));
        }
        return result;
    }

    @Override
    public List<Store> findPproductNameReverse() {
        return List.of();
    }
// Создать метод который будет обрабатывать продукты таким образом что название продукта будет перевёрнута в случае если в нём есть две буквы а или сделано через – если там три буквы а

}