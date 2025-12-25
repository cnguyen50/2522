package ca.bcit.comp2522.lab10;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/**
 * Represents a bookstore that manages a collection of novels.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 1.0
 */
public class BookStore
{

    private static final int DECADE_2000     = 2000;
    private static final int YEARS_IN_DECADE = 10;
    private static final int YEAR_TO_CHECK   = 1950;
    private static final int RANGE_START     = 1940;
    private static final int RANGE_END       = 1950;
    private static final int TITLE_LENGTH    = 150;

    private final String      bookStoreName;
    private final List<Novel> novels;

    /**
     * Constructs a bookstore.
     *
     * @param bookStoreName name of bookstore
     */
    public BookStore(final String bookStoreName)
    {
        this.bookStoreName = bookStoreName;
        this.novels = new ArrayList<>();

        novels.add(new Novel("The Adventures of Augie March", "Saul Bellow", 1953));
        novels.add(new Novel("All the King’s Men", "Robert Penn Warren", 1946));
        novels.add(new Novel("American Pastoral", "Philip Roth", 1997));
        novels.add(new Novel("An American Tragedy", "Theodore Dreiser", 1925));
        novels.add(new Novel("Animal Farm", "George Orwell", 1946));
        novels.add(new Novel("Appointment in Samarra", "John O'Hara", 1934));
        novels.add(new Novel("Are You There God? It's Me, Margaret.", "Judy Blume", 1970));
        novels.add(new Novel("The Assistant", "Bernard Malamud", 1957));
        novels.add(new Novel("At Swim-Two-Birds", "Flann O'Brien", 1938));
        novels.add(new Novel("Atonement", "Ian McEwan", 2002));
        novels.add(new Novel("Beloved", "Toni Morrison", 1987));
        novels.add(new Novel("The Berlin Stories", "Christopher Isherwood", 1946));
        novels.add(new Novel("The Big Sleep", "Raymond Chandler", 1939));
        novels.add(new Novel("The Blind Assassin", "Margaret Atwood", 2000));
        novels.add(new Novel("Blood Meridian", "Cormac McCarthy", 1986));
        novels.add(new Novel("Brideshead Revisited", "Evelyn Waugh", 1946));
        novels.add(new Novel("The Bridge of San Luis Rey", "Thornton Wilder", 1927));
        novels.add(new Novel("Call It Sleep", "Henry Roth", 1935));
        novels.add(new Novel("Catch-22", "Joseph Heller", 1961));
        novels.add(new Novel("The Catcher in the Rye", "J.D. Salinger", 1951));
        novels.add(new Novel("A Clockwork Orange", "Anthony Burgess", 1963));
        novels.add(new Novel("The Confessions of Nat Turner", "William Styron", 1967));
        novels.add(new Novel("The Corrections", "Jonathan Franzen", 2001));
        novels.add(new Novel("The Crying of Lot 49", "Thomas Pynchon", 1966));
        novels.add(new Novel("A Dance to the Music of Time", "Anthony Powell", 1951));
        novels.add(new Novel("The Day of the Locust", "Nathanael West", 1939));
        novels.add(new Novel("Death Comes for the Archbishop", "Willa Cather", 1927));
        novels.add(new Novel("A Death in the Family", "James Agee", 1958));
        novels.add(new Novel("The Death of the Heart", "Elizabeth Bowen", 1958));
        novels.add(new Novel("Deliverance", "James Dickey", 1970));
        novels.add(new Novel("Dog Soldiers", "Robert Stone", 1974));
        novels.add(new Novel("Falconer", "John Cheever", 1977));
        novels.add(new Novel("The French Lieutenant's Woman", "John Fowles", 1969));
        novels.add(new Novel("The Golden Notebook", "Doris Lessing", 1962));
        novels.add(new Novel("Go Tell It on the Mountain", "James Baldwin", 1953));
        novels.add(new Novel("Gone with the Wind", "Margaret Mitchell", 1936));
        novels.add(new Novel("The Grapes of Wrath", "John Steinbeck", 1939));
        novels.add(new Novel("Gravity's Rainbow", "Thomas Pynchon", 1973));
        novels.add(new Novel("The Great Gatsby", "F. Scott Fitzgerald", 1925));
        novels.add(new Novel("A Handful of Dust", "Evelyn Waugh", 1934));
        novels.add(new Novel("The Heart Is a Lonely Hunter", "Carson McCullers", 1940));
        novels.add(new Novel("The Heart of the Matter", "Graham Greene", 1948));
        novels.add(new Novel("Herzog", "Saul Bellow", 1964));
        novels.add(new Novel("Housekeeping", "Marilynne Robinson", 1981));
        novels.add(new Novel("A House for Mr. Biswas", "V.S. Naipaul", 1962));
        novels.add(new Novel("I, Claudius", "Robert Graves", 1934));
        novels.add(new Novel("Infinite Jest", "David Foster Wallace", 1996));
        novels.add(new Novel("Invisible Man", "Ralph Ellison", 1952));
        novels.add(new Novel("Light in August", "William Faulkner", 1932));
        novels.add(new Novel("The Lion, The Witch and the Wardrobe", "C.S. Lewis", 1950));
        novels.add(new Novel("Lolita", "Vladimir Nabokov", 1955));
        novels.add(new Novel("Lord of the Flies", "William Golding", 1954));
        novels.add(new Novel("The Lord of the Rings", "J.R.R. Tolkien", 1954));
        novels.add(new Novel("Loving", "Henry Green", 1945));
        novels.add(new Novel("Lucky Jim", "Kingsley Amis", 1954));
        novels.add(new Novel("The Man Who Loved Children", "Christina Stead", 1940));
        novels.add(new Novel("Midnight's Children", "Salman Rushdie", 1981));
        novels.add(new Novel("Money", "Martin Amis", 1984));
        novels.add(new Novel("The Moviegoer", "Walker Percy", 1961));
        novels.add(new Novel("Mrs. Dalloway", "Virginia Woolf", 1925));
        novels.add(new Novel("Naked Lunch", "William Burroughs", 1959));
        novels.add(new Novel("Native Son", "Richard Wright", 1940));
        novels.add(new Novel("Neuromancer", "William Gibson", 1984));
        novels.add(new Novel("Never Let Me Go", "Kazuo Ishiguro", 2005));
        novels.add(new Novel("1984", "George Orwell", 1948));
        novels.add(new Novel("On the Road", "Jack Kerouac", 1957));
        novels.add(new Novel("One Flew Over the Cuckoo's Nest", "Ken Kesey", 1962));
        novels.add(new Novel("The Painted Bird", "Jerzy Kosinski", 1965));
        novels.add(new Novel("Pale Fire", "Vladimir Nabokov", 1962));
        novels.add(new Novel("A Passage to India", "E.M. Forster", 1924));
        novels.add(new Novel("Play It as It Lays", "Joan Didion", 1970));
        novels.add(new Novel("Portnoy's Complaint", "Philip Roth", 1969));
        novels.add(new Novel("Possession", "A.S. Byatt", 1990));
        novels.add(new Novel("The Power and the Glory", "Graham Greene", 1939));
        novels.add(new Novel("The Prime of Miss Jean Brodie", "Muriel Spark", 1961));
        novels.add(new Novel("Rabbit, Run", "John Updike", 1960));
        novels.add(new Novel("Ragtime", "E.L. Doctorow", 1975));
        novels.add(new Novel("The Recognitions", "William Gaddis", 1955));
        novels.add(new Novel("Red Harvest", "Dashiell Hammett", 1929));
        novels.add(new Novel("Revolutionary Road", "Richard Yates", 1961));
        novels.add(new Novel("The Sheltering Sky", "Paul Bowles", 1949));
        novels.add(new Novel("Slaughterhouse-Five", "Kurt Vonnegut", 1969));
        novels.add(new Novel("Snow Crash", "Neal Stephenson", 1992));
        novels.add(new Novel("The Sot-Weed Factor", "John Barth", 1960));
        novels.add(new Novel("The Sound and the Fury", "William Faulkner", 1929));
        novels.add(new Novel("The Sportswriter", "Richard Ford", 1986));
        novels.add(new Novel("The Spy Who Came in from the Cold", "John le Carré", 1964));
        novels.add(new Novel("The Sun Also Rises", "Ernest Hemingway", 1926));
        novels.add(new Novel("Their Eyes Were Watching God", "Zora Neale Hurston", 1937));
        novels.add(new Novel("Things Fall Apart", "Chinua Achebe", 1959));
        novels.add(new Novel("To Kill a Mockingbird", "Harper Lee", 1960));
        novels.add(new Novel("To the Lighthouse", "Virginia Woolf", 1929));
        novels.add(new Novel("Tropic of Cancer", "Henry Miller", 1934));
        novels.add(new Novel("Ubik", "Philip K. Dick", 1969));
        novels.add(new Novel("Under the Net", "Iris Murdoch", 1954));
        novels.add(new Novel("Under the Volcano", "Malcolm Lowry", 1947));
        novels.add(new Novel("Watchmen", "Alan Moore and Dave Gibbons", 1986));
        novels.add(new Novel("White Noise", "Don DeLillo", 1985));
        novels.add(new Novel("White Teeth", "Zadie Smith", 2000));
        novels.add(new Novel("Wide Sargasso Sea", "Jean Rhys", 1966));
    }

    /**
     * Prints all titles in uppercase.
     */
    public void printAllTitles()
    {
        filteredStream(novels)
            .map(novel -> novel.getTitle().toUpperCase())
            .forEach(System.out::println);
    }

    /**
     * Prints all titles that contains a specified parameter.
     *
     * @param title the book title
     */
    public void printBookTitle(final String title)
    {
//        filteredStream(novels)
//            .filter(novel -> novel.getTitle().toLowerCase().contains(title.toLowerCase()))
//            .map(Novel::getTitle)
//            .forEach(System.out::println);

        filteredStream(novels)
            .map(Novel::getTitle)
            .filter(bookTitle ->
            {
                final String   lowerCaseTitle = bookTitle.toLowerCase();
                final String[] words          = lowerCaseTitle.split(" ");

                for(final String word : words)
                {
                    String trimWord;
                    trimWord = word;

                    if (trimWord.endsWith(",") || trimWord.endsWith("."))
                    {
                        trimWord = trimWord.substring(0, trimWord.length() - 1);
                    }

                    if (trimWord.equals(title.toLowerCase()))
                    {
                        return true;
                    }
                }
                return false;
            })
            .forEach(System.out::println);
    }

    /**
     * Prints all titles in alphabetical order, A-Z.
     */
    public void printTitlesInAlphaOrder()
    {
        filteredStream(novels)
            .map(Novel::getTitle)
            .sorted()
            .forEach(System.out::println);
    }

    /**
     * Prints all books grouped by given decade.
     *
     * @param decade the starting year of the decade
     */
    public void printGroupByDecade(final int decade)
    {
        filteredStream(novels)
            .filter(novel -> novel.getYearPublished() >= decade &&
                novel.getYearPublished() < decade + YEARS_IN_DECADE)
            .map(Novel::getTitle)
            .forEach(System.out::println);
    }

    /**
     * Prints the book with the longest title.
     */
    public void getLongest()
    {
        filteredStream(novels)
            .max(Comparator.comparingInt(n -> n.getTitle().length()))
            .ifPresent(novel -> System.out.println(novel.getTitle()));
    }

    /**
     * Returns true if a book is written in the given year.
     *
     * @param year the year to check
     * @return true if a book was written that year, otherwise false
     */
    public boolean isThereABookWrittenBetween(final int year)
    {
        return filteredStream(novels)
            .anyMatch(novel -> novel.getYearPublished() == year);
    }

    /**
     * Returns the number of books that contains a given word in the title.
     *
     * @param word the word to search for
     * @return count of books containing the word
     */
    public long howManyBooksContain(final String word)
    {
        return filteredStream(novels)
            .filter(n -> n.getTitle().toLowerCase().contains(word.toLowerCase()))
            .count();
    }

    /**
     * Returns the percentage of books written between the two years.
     *
     * @param first the first year
     * @param last  the last year
     * @return percentage of books in that range
     */
    public long whichPercentWrittenBetween(final int first, final int last)
    {
        final long count;
        final long totalBooks;

        totalBooks = filteredStream(novels).count();

        count = filteredStream(novels)
            .filter(n -> n.getYearPublished() >= first &&
                n.getYearPublished() <= last)
            .count();

        return (long) ((double) count / totalBooks * 100);
    }

    /**
     * Returns the oldest novel.
     *
     * @return the oldest novel
     */
    public Novel getOldestBook()
    {
        return filteredStream(novels)
            .min(Comparator.comparingInt(Novel::getYearPublished))
            .orElse(null);
    }

    /**
     * Returns all books where title length matches the given length.
     *
     * @param titleLength the desired title length
     * @return list of novels with matching title length
     */
    public List<Novel> getBooksThisLength(final int titleLength)
    {
        final List<Novel> matchLength = filteredStream(novels)
            .filter(n -> n.getTitle().trim().length() == titleLength)
            //.filter(n -> n.getTitle().replace(" ", "").trim().length() == titleLength)
            .toList();

        return matchLength;
    }

    /**
     * Returns a filtered stream of non-null novels.
     *
     * @param novels the list of novels
     * @return filtered stream
     */
    private static Stream<Novel> filteredStream(final List<Novel> novels)
    {
        return novels.stream()
            .filter(n -> n != null &&
                n.getTitle() != null &&
                n.getAuthorName() != null);
    }

    public static void main(final String[] args)
    {
        final BookStore   bookstore;
        final Novel       oldest;
        final List<Novel> fifteenCharTitles;

        bookstore = new BookStore("Classic Novels Collection");

        System.out.println("BookStore: " + bookstore.bookStoreName);

        System.out.println("\nAll Titles in UPPERCASE:");
        bookstore.printAllTitles();

        System.out.println("\nBook Titles Containing 'the':");
        bookstore.printBookTitle("the");

        System.out.println("\nAll Titles in Alphabetical Order:");
        bookstore.printTitlesInAlphaOrder();

        System.out.println("\nBooks from the 2000s:");
        bookstore.printGroupByDecade(DECADE_2000);

        System.out.println("\nLongest Book Title:");
        bookstore.getLongest();

        System.out.println("\nIs there a book written in " + YEAR_TO_CHECK + "?");
        System.out.println(bookstore.isThereABookWrittenBetween(YEAR_TO_CHECK));

        System.out.println("\nHow many books contain 'heart'?");
        System.out.println(bookstore.howManyBooksContain("heart"));

        System.out.printf("%nPercentage of books written between %d and %d:%n",
            RANGE_START, RANGE_END);
        System.out.println(bookstore.whichPercentWrittenBetween(RANGE_START, RANGE_END) + "%");

        System.out.println("\nOldest book:");
        oldest = bookstore.getOldestBook();
        System.out.println(oldest.getTitle()
            + " by "
            + oldest.getAuthorName()
            + ", "
            + oldest.getYearPublished());

        System.out.println("\nBooks with titles " + TITLE_LENGTH + " characters long:");
        fifteenCharTitles = bookstore.getBooksThisLength(TITLE_LENGTH);
        fifteenCharTitles.forEach(novel -> System.out.println(novel.getTitle()));
    }
}
