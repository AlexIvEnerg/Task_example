import java.time.Year;
import java.util.SortedMap;
import java.util.TreeMap;

public class Library {

    private Year publicYear;
    private  Integer anOrderlyYear = 0;

    SortedMap<Integer, Book> arch = new TreeMap<>();

    public Library() {
        publicYear = Year.now();
    }

    public void setYear(Year publYear) {
        this.publicYear = publYear;
        anOrderlyYear = publicYear.getValue();
    }

    public Integer getAnOrderlyYear() { return anOrderlyYear; }

    public void setArch(Book book) {
        arch.put(anOrderlyYear, book);
    }

    public void delBook(String author) {
        for (Integer varOfYear : arch.keySet()) {
            if (arch.get(varOfYear).getAuthor().equals(author)) { arch.remove(varOfYear); }
        }
    }

}
