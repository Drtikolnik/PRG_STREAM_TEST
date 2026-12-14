void main() {

    /// UKOL 1
        System.out.println("--- 1 ---");

        List<Integer> orders = List.of(120, 499, 50, 1200, 999, 300, 75, 499, 1500, 2, 3);

        Predicate<Integer> delitelne3 = s-> s%3==0; // filtr delitelne 3
        Consumer<Integer> print =  System.out::println;

        orders.stream()
                .filter(delitelne3)
                .forEach(print);



    /// UKOL 2
        System.out.println("--- 2 ---");

        List<String> emails = List.of(
                "anna.novak@skola.cz", "tomas@firma.com", "eva@skola.cz", "x@y.cz", "jan.kralfirma.com"
        );

        Function<String,List> f = s-> List.of(s.split("@"));
        Predicate<String> domenaSkoly = s-> s.equals("skola.cz"); // filtr mensi nez 5
        Consumer<String> print2 =  System.out::println;

        emails.stream()
                .map(f)
                .filter(domenaSkoly)
                .forEach(print);



    /// UKOL 3
    System.out.println("--- 3 ---");

    List<Integer> nums = List.of(18, 4, 27, 9, 12, 33, 5);

    Predicate<Integer> delitelne6 = s-> s%6==0; // filtr delitelne 6
    Consumer<Integer> print3 =  System.out::println;

    nums.stream()
            .filter(delitelne6)
            .min(Comparator.naturalOrder())
                .stream()
                .forEach(print);



    /// UKOL 4
    System.out.println("--- 4 ---");

    List<Movie> movies = List.of(
            new Movie("Matmix", 1.7),
            new Movie("Avanar", 3.9),
            new Movie("Shnek", 2.1),
            new Movie("Interplannar", 0.2),
            new Movie("Dogs", 8.6)

    );

    Predicate<Double> hodnoceni = rating-> rating>=8;
    Consumer<Movie> print4 =  System.out::println;

    //movies.stream()
    //        .filter(hodnoceni)
    //        .forEachOrdered(getRating-> getRating=getRating);






    /// UKOL 5
    System.out.println("--- 5 ---");

    List<String> tags = List.of("java", "stream");

    //List<String> slova = List.of(tags.split(" "));
    Predicate<String> delka4 = s-> s.length()>=4; // filtr mensi nez 5
    Function<String,String> f2 = s -> s.toUpperCase();
    Consumer<String> print5 =  System.out::println;


    tags.stream()
            .filter(delka4)
            .map(f2)
            .forEach(print5);





















}
public class Movie {

    private String title;
    private double rating;

    public Movie(String title, double rating) {
        this.title = title;
        this.rating = rating;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
