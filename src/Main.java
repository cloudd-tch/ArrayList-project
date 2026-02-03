import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       //1. merge unique elements
       System.out.println("PRACTICE 1:");
       ArrayList<String> books1 = new ArrayList<>();
        books1.add("1984");
        books1.add("The Tender Is Flesh");
        books1.add("Flowers For Algernon");
        books1.add("The Picture of Dorian Gray");
       ArrayList<String> books2 = new ArrayList<>();
        books2.add("The Picture of Dorian Gray");
        books2.add("О Чем Молчит Ласточка");
        books2.add("They Both Die at the End");
        books2.add("1984");
       ArrayList<String> booksUnique = new ArrayList<>();
        booksUnique.addAll(books1);
        for(int i = 0; i < books2.size(); i++){
            String book = books2.get(i);
            if(!booksUnique.contains(book)){
                booksUnique.add(book);
            }
        }
       System.out.println(booksUnique);

        //2. find max element
        System.out.println("PRACTICE 2:");
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Titanic");
        movies.add("Return to Silent Hill");
        movies.add("Old Boy");
        movies.add("Twilight");
        movies.add("Harry Potter and the Goblet of Fire");
        String currentMovie = movies.get(0);
        for(int i = 1; i < movies.size(); i++){
            if(movies.get(i).length() > currentMovie.length()){
                currentMovie = movies.get(i);
            }
        }
        System.out.println(currentMovie);

        //3. count occurences
        System.out.println("PRACTICE 3:");
        ArrayList<String> food = new ArrayList<>();
        food.add("Pizza");
        food.add("Ramen");
        food.add("Pizza");
        food.add("Pasta");
        food.add("Salad");
        food.add("Pizza");
        int k = 0;
        for(int i = 0; i < food.size(); i++){
          if(food.get(i).equals("Pizza")){
              k++;
          }
        }
        System.out.println("There are " + k + " pizzas on the table.");

        //4. remove all matching elements
        System.out.println("PRACTICE 4:");
        ArrayList<String> ponies = new ArrayList<>();
        ponies.add("unicorn");
        ponies.add("pony");
        ponies.add("pegasus");
        ponies.add("alicorn");
        ponies.add("alicorn");
        ponies.add("pony");
        ponies.add("unicorn");
        ponies.add("pegasus");
        for(int i = ponies.size()-1; i >= 0; i--){
            if(ponies.get(i).equals("alicorn")){
                ponies.remove(i);
            }
        }
        System.out.println(ponies);

        //5. replace all elements
        System.out.println("PRACTICE 5:");
        ArrayList<String> colors = new ArrayList<>();
        colors.add("red");
        colors.add("black");
        colors.add("white");
        colors.add("purple");
        colors.add("brown");
        colors.add("green");
        for(int i = 0; i < colors.size(); i++){
            colors.set(i, "yellow");
        }
        System.out.println(colors);

        //6. check sublist presence
        System.out.println("PRACTICE 6:");
        ArrayList<Object> insects = new ArrayList<>();
        insects.add("praying mantis");
        insects.add("ladybug");
        insects.add("dragonfly");
        insects.add("damselfly");
        ArrayList<String> butterflies =  new ArrayList<>();
        butterflies.add("blue copper");
        butterflies.add("pipevine swallowtail");
        butterflies.add("brimstone");
        insects.add(butterflies);
        boolean hasSublist = false;
        for(Object object: insects){
            if(object instanceof ArrayList){
                hasSublist = true;
                break;
            }
        } if(hasSublist){
            System.out.println("Exact spices are mentioned in the array list.");
        } else {
            System.out.println("No exact spices mentioned in the array list.");
        }

        //7. find index of element
        System.out.println("PRACTICE 7:");
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("lily");
        flowers.add("lilac");
        flowers.add("rose");
        flowers.add("rose");
        flowers.add("peony");
        flowers.add("rose");
        System.out.println("The first rose is at index " + flowers.indexOf("rose") + ", the last rose is at index " + flowers.lastIndexOf("rose"));

        //8. remove duplicates
        System.out.println("PRACTICE 8:");
        ArrayList<String> animals = new ArrayList<>();
        animals.add("wolf");
        animals.add("owl");
        animals.add("owl");
        animals.add("deer");
        animals.add("cat");
        animals.add("wolf");
        Set<String> set = new HashSet<>(animals);
        animals.clear();
        animals.addAll(set);
        System.out.println(animals);

        //9. convert ArrayList to Array
        System.out.println("PRACTICE 9:");
        ArrayList<String> HelloKittyAndFriends = new ArrayList<>();
        HelloKittyAndFriends.add("Hello Kitty");
        HelloKittyAndFriends.add("My Melody");
        HelloKittyAndFriends.add("Cinnamoroll");
        HelloKittyAndFriends.add("Kuromi");
        HelloKittyAndFriends.add("Pochacco");
        String[] array = HelloKittyAndFriends.toArray(new String[0]);
        System.out.println(HelloKittyAndFriends);

        //10. convert Array to ArrayList
        System.out.println("PRACTICE 10:");
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(17);
        nums.add(67);
        nums.add(505);
        int[] numsArray = new int[nums.size()];
        for(int i = 0; i < nums.size(); i++){
            numsArray[i] = nums.get(i);
        }
        System.out.println(nums);

        //11. find common elements
        System.out.println("PRACTICE 11:");
        ArrayList<String> indieGames = new ArrayList<>();
        indieGames.add("Mouthwashing");
        indieGames.add("Omori");
        indieGames.add("Sally Face");
        ArrayList<String> indieGames1 = new ArrayList<>();
        indieGames1.add("Fran Bow");
        indieGames1.add("Mouthwashing");
        indieGames1.add("Doki Doki Literature Club");
        for(int i = 0; i < indieGames.size(); i++){
            for(int  j = 0; j < indieGames1.size(); j++) {
                if(indieGames.get(i).equals(indieGames1.get(j))) {
                  System.out.println("There is a common element " + indieGames.get(i));
                } else {
                    System.out.println("No matches.");
                }
            }
        }

        //12. remove even-length strings
        System.out.println("PRACTICE 12:");
        ArrayList<String> names = new ArrayList<>();
        names.add("Dariia");
        names.add("Ayana");
        names.add("Isayama");
        for(int i = names.size()-1; i >= 0; i--) {
            if(names.get(i).length() % 2 == 0) {
                names.remove(names.get(i));
            }
        } System.out.println(names);

        //13. find smallest element
        System.out.println("PRACTICE 13:");
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Creep");
        songs.add("Crack Baby");
        songs.add("Heavenly");
        songs.add("505");
        System.out.println("The shortest song name in the list is " + Collections.min(songs));

        //14. replace all vowels
        System.out.println("PRACTICE 14:");
        for(int i = songs.size()-1; i >= 0; i--) {
            char[] letters = songs.get(i).toCharArray();
            for(int y = 0; y < letters.length; y++) {
                char yy = letters[y];
                char yyL = Character.toLowerCase(yy);
                if (yyL == 'a' || yyL == 'o' || yyL == 'e' || yyL == 'u' || yyL == 'i') {
                    letters[y] = '$';
                } songs.set(i, new String(letters));
            }
        } System.out.println(songs);

        //15.partition ArrayList
        System.out.println("PRACTICE 15:");
        ArrayList<Integer> numbers1 = new ArrayList<>();
        numbers1.add(10);
        numbers1.add(31);
        numbers1.add(9);
        ArrayList<Integer> numbers2 = new ArrayList<>();
        numbers2.add(11);
        numbers2.add(26);
        numbers2.add(0);
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        for(int i = numbers1.size()-1; i >= 0; i--){
            if(numbers1.get(i) % 2 == 0) {
                even.add(numbers1.get(i));
            } else {
                odd.add(numbers1.get(i));
            }
        }
        for(int i = numbers2.size()-1; i >= 0; i--){
            if(numbers2.get(i) % 2 == 0) {
                even.add(numbers2.get(i));
            } else {
                odd.add(numbers2.get(i));
            }
        }
        System.out.println("The odd numbers in the list: " + odd);
        System.out.println("The even numbers in the list: " + even);

        //16. rotate element
        System.out.println("PRACTICE 16:");
        ArrayList<String> days = new ArrayList<>();
        days.add("monday");
        days.add("tuesday");
        days.add("wednesday");
        days.add("thursday");
        days.add("friday");
        days.add("saturday");
        days.add("sunday");
        Collections.rotate(days, 2);
        System.out.println("Rotated: " + days);

        //17. remove null values
        System.out.println("PRACTICE 17:");
        ArrayList<String> stNames = new ArrayList<>();
        stNames.add("Jibek");
        stNames.add(null);
        stNames.add("Aiperi");
        stNames.add(null);
        stNames.add("Akim");
        for(int i = 0; i < stNames.size(); i++) {
            if(stNames.get(i) == null) {
                stNames.remove(i);
            }
        } System.out.println(stNames);

        //18. find 2nd largest element
        System.out.println("PRACTICE 18:");
        ArrayList<String> cartoons = new ArrayList<>();
        cartoons.add("Gravity Falls");
        cartoons.add("The Amazing World Of Gumball");
        cartoons.add("The Amazing Digital Circus");
        cartoons.add("Helluva Boss");
        cartoons.add("Metal Family");
        String first = cartoons.get(0);
        String second = "";
        for (int i = 1; i < cartoons.size(); i++) {
            String current = cartoons.get(i);
            if (current.length() > first.length()) {
                second = first;
                first = current;
            } else if (current.length() > second.length() && !current.equals(first)) {
                second = current;
            }
        } System.out.println("The second longest: " + second);

        //19.replace elements with length
        System.out.println("PRACTICE 19:");
        ArrayList<Object> fruits = new ArrayList<>();
        fruits.add("banana");
        fruits.add("kiwi");
        fruits.add("watermelon");
        fruits.add("apple");
        for(int i = 0; i < fruits.size(); i++) {
            String theFruit =(String) fruits.get(i);
            fruits.set(i, theFruit.length());
        } System.out.println(fruits);

        //20. create nested ArrayList
        System.out.println("PRACTICE 20:");
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        ArrayList<String> itDepartment = new ArrayList<>();
        itDepartment.add("Aman");
        itDepartment.add("Aida");
        ArrayList<String> hrDepartment = new ArrayList<>();
        hrDepartment.add("Ayana");
        departments.add(itDepartment);
        departments.add(hrDepartment);
        System.out.println(departments);
    }
}