import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book book = new Book();  boolean b;
        do {
            System.out.println("Выберите желаемой действие - поиск, добавление или удаление книги");
            System.out.println("search | append | delete ");
            Scanner scanner = new Scanner(System.in);
            String input = " ";
            Pattern pattern = Pattern.compile("([a-z]{6})");
            if (scanner.hasNext()) {
                input = scanner.next();
                Matcher matcher = pattern.matcher(input);
                b = matcher.matches();
                if (b) {
                    switch (input) {
                        case "search":
                            System.out.println("Назовите, какого автора и жанра нужно найти книгу " + '\n');
                            System.out.println("Автор: ");
                            scanner = new Scanner(System.in);
                            String nameOfAuth = scanner.next();
                            System.out.println('\n' + "Жанр: "); // scanner = new Scanner(System.in);
                            String genre = scanner.next();
                            // "Entries in arch: " + library.arch.size());
                            for (Integer varOfYear : library.arch.keySet()) {
                                System.out.println("Author: "+ nameOfAuth);
                                Book exc = library.arch.get(varOfYear);
                                if (nameOfAuth.equals(exc.getAuthor())
                                        || genre.equals(exc.getGenre())) {
                                    System.out.println("Это - искомая книга: " + exc.getTitle() + '\n');
                                }
                            }
                            break;
                        case "append":
                            appendBook(library, book);
                            // System.out.println("anOrderlyYear: " + library.getAnOrderlyYear());
                            library.setArch(book);
                            break;
                        case "delete":
                            System.out.println("Укажите автора книги, требуемой для ликвидации: ");
                            library.delBook(scanner.next());
                            break;
                    }
                }
            }  else System.out.println("Перенаберите команду, не выходя за длину указанных " + '\n');
            System.out.println("Entries in arch: "+ library.arch.size());
            System.out.println("Укажите, хотите ли Вы продолжить работу в программе ");
            System.out.println("Yes | No ");
            scanner = new Scanner(System.in);
            Pattern pattern1 = Pattern.compile("(Yes)");
            Matcher matcher1 = pattern1.matcher(scanner.next());
            b = matcher1.matches();
        } while (b);
        System.out.println("Спасибо, завершим работу!");
    }

    public static void appendBook(Library library, Book book) {
        System.out.println('\n');
        System.out.println("Введите характеристики книги: ");
        System.out.println("Автор: ");
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String author = scanner.next();
            book.setAuthor(author);
        }
        // System.out.println('\n');
        System.out.println("Жанр: ");
        scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String genre = scanner.next();
            book.setGenre(genre);
        }
        //System.out.println('\n');
        System.out.println("Название: ");
        scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String title = scanner.next();
            book.setTitle(title);
        }
        //System.out.println('\n');
        System.out.println("Год издания: ");
        scanner = new Scanner(System.in);
        if (scanner.hasNextInt()) {
            Year publicYear = Year.of(scanner.nextInt()) ;
            library.setYear(publicYear);
        }
        else System.out.println("Вводите наименование верными символами !"+'\n');
    }
}



