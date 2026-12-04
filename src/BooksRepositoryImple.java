import java.util.ArrayList;
import java.util.List;

public class BooksRepositoryImple implements BooksRepository {
    List<Books> books = new ArrayList<>();

    BooksRepositoryImple(List<Books> books) {
        this.books = books;
    }

    public List<Books> books() {
        return books;
    }

    @Override
    public List<Books> findGenreNegativePrice(String genre) {
        List<Books> result = new ArrayList<>();
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getGenre().equals(genre) && books.get(i).getPrice() < 0) {
                result.add(books.get(i));
            }
        }
        return result;
    }
}
