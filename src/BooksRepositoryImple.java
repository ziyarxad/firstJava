import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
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

    //    Создать метод который будет находить книги по определённому автору общая количество страниц этих книг не должно превышать 100 страниц
    @Override
    public int findCountPagesNo100() {
        int count = 0;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getPage() < 100) {
                count++;
            }
        }
        return count;
    }
//    Создать метод который будет находить общее количество книг по определённому автору записывать её файл при этом каждую книгу в свой собственный файл

    @Override
    public void findCountBookfile(String name) throws IOException {
        int count = 0;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getName().equals(name)) {
                count++;
            }
            File file = new File("New");
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(books.get(i).getName() + "\n");
            fileWriter.flush();
            fileWriter.close();
        }
        System.out.println("Count: " + count);
    }

    @Override
    public int findTotalFirstLastBook(String name) {
        int total = 0;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getName().startsWith(name) && books.get(i).getName().endsWith(name)) {
                total = total + books.get(i).getPrice();
            }
        }
        return total;
    }

}
