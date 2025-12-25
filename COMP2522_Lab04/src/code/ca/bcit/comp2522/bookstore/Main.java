package ca.bcit.comp2522.bookstore;

/**
 * Runs the Bookstore application.
 * Creates and compares Books, Biographies, and Autobiographies.
 *
 * @author Calvin Nguyen
 * @author Taylor Hillier
 * @version 3.0
 */
public final class Main
{
    // Day Constants
    private static final int DAY_1  = 1;
    private static final int DAY_2  = 2;
    private static final int DAY_3  = 3;
    private static final int DAY_4  = 4;
    private static final int DAY_5  = 5;
    private static final int DAY_11 = 11;
    private static final int DAY_12 = 12;
    private static final int DAY_14 = 14;
    private static final int DAY_16 = 16;
    private static final int DAY_18 = 18;
    private static final int DAY_19 = 19;
    private static final int DAY_20 = 20;
    private static final int DAY_21 = 21;
    private static final int DAY_24 = 24;
    private static final int DAY_25 = 25;
    private static final int DAY_28 = 28;
    private static final int DAY_29 = 29;
    private static final int DAY_30 = 30;

    // Month Constants
    private static final int JAN = 1;
    private static final int FEB = 2;
    private static final int MAR = 3;
    private static final int APR = 4;
    private static final int MAY = 5;
    private static final int JUN = 6;
    private static final int JUL = 7;
    private static final int AUG = 8;
    private static final int SEP = 9;
    private static final int OCT = 10;
    private static final int NOV = 11;
    private static final int DEC = 12;

    // Year Constants
    private static final int YEAR_1755 = 1755;
    private static final int YEAR_1775 = 1775;
    private static final int YEAR_1804 = 1804;
    private static final int YEAR_1813 = 1813;
    private static final int YEAR_1817 = 1817;
    private static final int YEAR_1819 = 1819;
    private static final int YEAR_1851 = 1851;
    private static final int YEAR_1869 = 1869;
    private static final int YEAR_1874 = 1874;
    private static final int YEAR_1879 = 1879;
    private static final int YEAR_1888 = 1888;
    private static final int YEAR_1891 = 1891;
    private static final int YEAR_1896 = 1896;
    private static final int YEAR_1903 = 1903;
    private static final int YEAR_1918 = 1918;
    private static final int YEAR_1925 = 1925;
    private static final int YEAR_1926 = 1926;
    private static final int YEAR_1927 = 1927;
    private static final int YEAR_1928 = 1928;
    private static final int YEAR_1929 = 1929;
    private static final int YEAR_1935 = 1935;
    private static final int YEAR_1936 = 1936;
    private static final int YEAR_1940 = 1940;
    private static final int YEAR_1945 = 1945;
    private static final int YEAR_1947 = 1947;
    private static final int YEAR_1948 = 1948;
    private static final int YEAR_1949 = 1949;
    private static final int YEAR_1950 = 1950;
    private static final int YEAR_1952 = 1952;
    private static final int YEAR_1955 = 1955;
    private static final int YEAR_1960 = 1960;
    private static final int YEAR_1965 = 1965;
    private static final int YEAR_1969 = 1969;
    private static final int YEAR_1974 = 1974;
    private static final int YEAR_1981 = 1981;
    private static final int YEAR_1991 = 1991;
    private static final int YEAR_1994 = 1994;
    private static final int YEAR_2004 = 2004;
    private static final int YEAR_2007 = 2007;
    private static final int YEAR_2011 = 2011;
    private static final int YEAR_2012 = 2012;
    private static final int YEAR_2013 = 2013;
    private static final int YEAR_2014 = 2014;
    private static final int YEAR_2015 = 2015;
    private static final int YEAR_2016 = 2016;

    /**
     * Entry point for testing the bookstore classes.
     *
     * @param args command line arguments unused
     */
    public static void main(final String[] args)
    {
        final Author orwell;
        final Author lee;
        final Author austen;
        final Author fitzgerald;
        final Author melville;
        final Book book1;
        final Book book2;
        final Book book3;
        final Book book4;
        final Book book5;
        final Author caro;
        final Author isaacson;
        final Author gilbert;
        final Author chernow;
        final Person moses;
        final Person jobs;
        final Person churchill;
        final Person hamilton;
        final Person einstein;
        final Biography bio1;
        final Biography bio2;
        final Biography bio3;
        final Biography bio4;
        final Biography bio5;
        final Author frank;
        final Author mandela;
        final Author gandhi;
        final Author angelou;
        final Author malcolmX;
        final Autobiography auto1;
        final Autobiography auto2;
        final Autobiography auto3;
        final Autobiography auto4;
        final Autobiography auto5;

        orwell = new Author(
            new Name("George", "Orwell"),
            new Date(DAY_25, JUN, YEAR_1903),
            new Date(DAY_21, JAN, YEAR_1950),
            "Dystopian Fiction"
        );

        lee = new Author(
            new Name("Harper", "Lee"),
            new Date(DAY_28, APR, YEAR_1926),
            new Date(DAY_19, FEB, YEAR_2016),
            "Southern Gothic"
        );

        austen = new Author(
            new Name("Jane", "Austen"),
            new Date(DAY_16, DEC, YEAR_1775),
            new Date(DAY_18, JUL, YEAR_1817),
            "Romance"
        );

        fitzgerald = new Author(
            new Name("F. Scott", "Fitzgerald"),
            new Date(DAY_24, SEP, YEAR_1896),
            new Date(DAY_21, DEC, YEAR_1940),
            "Modernist Fiction"
        );

        melville = new Author(
            new Name("Herman", "Melville"),
            new Date(DAY_1, AUG, YEAR_1819),
            new Date(DAY_28, SEP, YEAR_1891),
            "Adventure"
        );


        book1 = new Book(
            "1984",
            YEAR_1949,
            orwell
        );

        book2 = new Book(
            "To Kill a Mockingbird",
            YEAR_1960,
            lee
        );

        book3 = new Book(
            "Pride and Prejudice",
            YEAR_1813,
            austen
        );

        book4 = new Book(
            "The Great Gatsby",
            YEAR_1925,
            fitzgerald
        );

        book5 = new Book(
            "Moby-Dick",
            YEAR_1851,
            melville
        );


        caro = new Author(
            new Name("Robert", "Caro"),
            new Date(DAY_30, OCT, YEAR_1935),
            null,
            "Historical Biography"
        );

        isaacson = new Author(
            new Name("Walter", "Isaacson"),
            new Date(DAY_20, MAY, YEAR_1952),
            null,
            "Biography"
        );

        gilbert = new Author(
            new Name("Martin", "Gilbert"),
            new Date(DAY_25, OCT, YEAR_1936),
            new Date(DAY_3, FEB, YEAR_2015),
            "Historical Biography"
        );

        chernow = new Author(
            new Name("Ron", "Chernow"),
            new Date(DAY_3, MAR, YEAR_1949),
            null,
            "Historical Biography"
        );


        moses = new Person(
            new Name("Robert", "Moses"),
            new Date(DAY_18, DEC, YEAR_1888),
            new Date(DAY_29, JUL, YEAR_1981)
        );

        jobs = new Person(
            new Name("Steve", "Jobs"),
            new Date(DAY_24, FEB, YEAR_1955),
            new Date(DAY_5, OCT, YEAR_2011)
        );

        churchill = new Person(
            new Name("Winston", "Churchill"),
            new Date(DAY_30, NOV, YEAR_1874),
            new Date(DAY_24, JAN, YEAR_1965)
        );

        hamilton = new Person(
            new Name("Alexander", "Hamilton"),
            new Date(DAY_11, JAN, YEAR_1755),
            new Date(DAY_12, JUL, YEAR_1804)
        );

        einstein = new Person(
            new Name("Albert", "Einstein"),
            new Date(DAY_14, MAR, YEAR_1879),
            new Date(DAY_18, APR, YEAR_1955)
        );


        bio1 = new Biography(
            "The Power Broker",
            YEAR_1974,
            caro,
            moses
        );

        bio2 = new Biography(
            "Steve Jobs",
            YEAR_2011,
            isaacson,
            jobs
        );

        bio3 = new Biography(
            "Churchill: A Life",
            YEAR_1991,
            gilbert,
            churchill
        );

        bio4 = new Biography(
            "Alexander Hamilton",
            YEAR_2004,
            chernow,
            hamilton
        );

        bio5 = new Biography(
            "Einstein: His Life and Universe",
            YEAR_2007,
            isaacson,
            einstein
        );

        frank = new Author(
            new Name("Anne", "Frank"),
            new Date(DAY_12, JUN, YEAR_1929),
            new Date(DAY_12, MAR, YEAR_1945),
            "Historical Memoir");

        mandela = new Author(
            new Name("Nelson", "Mandela"),
            new Date(DAY_18, JUL, YEAR_1918),
            new Date(DAY_5, DEC, YEAR_2013),
            "Political Memoir");

        gandhi = new Author(
            new Name("Mahatma", "Gandhi"),
            new Date(DAY_2, OCT, YEAR_1869),
            new Date(DAY_30, JAN, YEAR_1948),
            "Spiritual Memoir");

        angelou = new Author(
            new Name("Maya", "Angelou"),
            new Date(DAY_4, APR, YEAR_1928),
            new Date(DAY_28, MAY, YEAR_2014),
            "Poetry / Memoir");

        malcolmX = new Author(
            new Name("Malcolm", "X"),
            new Date(DAY_19, MAY, YEAR_1925),
            new Date(DAY_21, FEB, YEAR_1965),
            "Civil Rights Memoir");

        auto1 = new Autobiography(
            "The Diary of a Young Girl",
            YEAR_1947,
            frank
        );

        auto2 = new Autobiography(
            "Long Walk to Freedom",
            YEAR_1994,
            mandela
        );

        auto3 = new Autobiography(
            "The Story of My Experiments with Truth",
            YEAR_1927,
            gandhi
        );

        auto4 = new Autobiography(
            "I Know Why the Caged Bird Sings",
            YEAR_1969,
            angelou
        );

        auto5 = new Autobiography(
            "Autobiography of Malcolm X",
            YEAR_1965,
            malcolmX
        );


        System.out.println("Books:");
        book1.display();
        book2.display();
        book3.display();
        book4.display();
        book5.display();

        System.out.println("\nBiographies:");
        bio1.display();
        bio2.display();
        bio3.display();
        bio4.display();
        bio5.display();

        System.out.println("\nAutobiographies:");
        auto1.display();
        auto2.display();
        auto3.display();
        auto4.display();
        auto5.display();

        System.out.println("\nReversible Demonstrations:");
        book1.backward();
        bio2.backward();
        auto3.backward();

        System.out.println("\n=== Comparison Tests ===");

        // Book comparison
        final StringBuilder bookComparison;
        bookComparison = new StringBuilder();

        bookComparison.append("Comparing '")
            .append(book1.getTitle())
            .append("' and '")
            .append(book4.getTitle())
            .append("': ")
            .append(book1.compareTo(book4));

        System.out.println(bookComparison);

        // Author comparison
        final StringBuilder authorComparison;
        authorComparison = new StringBuilder();

        authorComparison.append("Comparing ")
            .append(orwell.getName().getFirst())
            .append(" ")
            .append(orwell.getName().getLast())
            .append(" and ")
            .append(austen.getName().getFirst())
            .append(" ")
            .append(austen.getName().getLast())
            .append(": ")
            .append(orwell.compareTo(austen));

        System.out.println(authorComparison);

        // Biography comparison
        final StringBuilder bioComparison;
        bioComparison = new StringBuilder();

        bioComparison.append("Comparing ")
            .append(bio3.getSubject().getName().getFirst())
            .append(" ")
            .append(bio3.getSubject().getName().getLast())
            .append(" and ")
            .append(bio5.getSubject().getName().getFirst())
            .append(" ")
            .append(bio5.getSubject().getName().getLast())
            .append(" biographies: ")
            .append(bio3.equals(bio5));

        System.out.println(bioComparison);

        // Identical subject comparison
        final Biography sameAsBio2;
        sameAsBio2 = new Biography("Another "
            + jobs.getName().getFirst() + " " + jobs.getName().getLast() + " Bio",
            YEAR_2012, isaacson, jobs);

        final StringBuilder identicalComparison;
        identicalComparison = new StringBuilder();

        identicalComparison.append("Comparing identical subjects (")
            .append(bio2.getSubject().getName().getFirst())
            .append(" ")
            .append(bio2.getSubject().getName().getLast())
            .append(" bios): ")
            .append(bio2.equals(sameAsBio2));

        System.out.println(identicalComparison);
    }
}
