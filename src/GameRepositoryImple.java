import java.util.ArrayList;
import java.util.List;

public class GameRepositoryImple implements GameRepositroy {
    List<Game> games;

    GameRepositoryImple(List<Game> games) {
        this.games = games;
    }

    public List<Game> games() {
        return games;
    }

    //    Создать метод который будет искать все компьютерные игры по диапазону возраста который допустим для игрока
    @Override
    public List<Game> findCompAge(int agemin, int agemax) {
        List<Game> result = new ArrayList<>();
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).getAge() > agemin && games.get(i).getAge() < agemax) {
                result.add(games.get(i));
            }
        }
        return result;
    }

    //Создать метод который будет переворачивать название компьютерной игры а в в центр поставить это название не перевёрнутые
    @Override
    public List<Game> findReverseCenterAB() {
        List<Game> result = new ArrayList<>();
        for (int i = 0; i < games.size(); i++) {
            String fp = games.get(i).getName().substring(0, games.get(i).getName().length() / 2);
            String lp = games.get(i).getName().substring(games.get(i).getName().length() / 2);
            String empty = "";
            for (int j = games.get(i).getName().length() - 1; j >= 0; j--) {
                empty = empty + games.get(i).getName().charAt(j);
            }
            games.get(i).setName(fp + empty + lp);
            result.add(games.get(i));
        }
        return result;
    }

    //Создать метод который будет находить игру самую длинным названием увеличите его стоимость на 100%
    @Override
    public Game findNamePrice100() {
        Game maxGame = null;
        String maxName = "";
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).getName().length() > maxName.length()) {
                maxName = games.get(i).getName();
                maxGame = games.get(i);
            }
        }
        maxGame.setPrice(maxGame.getPrice() * 2);
        return maxGame;
    }
//    Создать метод который будет находить самую дешёвую игру и продублировать каждую букву а название игры пять раз

    @Override
    public Game findMinPriceGame() {
        Game minGame = games.get(0);
        int min = games.get(0).getPrice();
        for (int i = 0; i < games.size(); i++) {
            if (games.get(i).getPrice() < min) {
                min = games.get(i).getPrice();
                minGame = games.get(i);
            }
        }
        String name = minGame.getName();
        String empty = "";
        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == 'a') {
                for (int j = 0; j < 5; j++) {
                    empty = empty + 'a';
                }
            } else {
                empty = empty + name.charAt(i);
            }
        }
        minGame.setName(empty);
        return minGame;
    }

    //Создать метод который будет продублировать каждую единицу по три раза в цене этой игры
    @Override
    public Game findDubleThreezeroprice() {
        Game found = null;
        for (int i = 0; i < games.size(); i++) {
            String price = games.get(i).getPrice() + "";
            String empty = "";
            for (int j = 0; j < price.length(); j++) {
                if (price.charAt(j) == '1') {
                    for (int j1 = 0; j1 < 3; j1++) {
                        empty = empty + '1';
                    }
                } else {
                    empty = empty + price.charAt(j);
                }
            }

            games.get(i).setPrice(Integer.parseInt(empty));
            found = games.get(i);
        }
        return found;
    }
}