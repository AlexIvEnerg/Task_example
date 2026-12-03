import java.util.*;

public class Main {
    public static void main(String[] args) {
        String text = "Пример фразы, строки для подсчёта количества различных слов в строке. " +
                "Пример использования различных слов во фразе.";
        List<String> list = new ArrayList<>(Arrays.asList(text.split(" ")));
        SortedSet<String> orderingWords = new TreeSet<>();

        boolean b = orderingWords.addAll(list);
        /*
        for (String word : list) {
            orderingWords.add(word);

        } */
        System.out.println("Подсчёт количества слов "+'\n');
        for (String elem : orderingWords) {
            int vol = 0;
            for (String word : list) {
                if (elem.equals(word)) {
                    vol++;
                }
            }
            System.out.println(elem+" = "+vol);
        }
    }
}