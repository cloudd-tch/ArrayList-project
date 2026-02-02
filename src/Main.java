import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       //1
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

        //2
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

        //3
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

        //4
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

        //5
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

        //6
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

        //7
        System.out.println("PRACTICE 7:");
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("lily");
        flowers.add("lilac");
        flowers.add("rose");
        flowers.add("rose");
        flowers.add("peony");
        flowers.add("rose");
        System.out.println("The first rose is at index " + flowers.indexOf("rose") + ", the last rose is at index " + flowers.lastIndexOf("rose"));

        //8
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

        //9
        System.out.println("PRACTICE 9:");
        ArrayList<String> HelloKittyAndFriends = new ArrayList<>();
        HelloKittyAndFriends.add("Hello Kitty");
        HelloKittyAndFriends.add("My Melody");
        HelloKittyAndFriends.add("Cinnamoroll");
        HelloKittyAndFriends.add("Kuromi");
        HelloKittyAndFriends.add("Pochacco");
        String[] array = HelloKittyAndFriends.toArray(new String[0]);
        System.out.println(HelloKittyAndFriends);

        //10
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

        //11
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

        //12
        System.out.println("PRACTICE 12:");
        ArrayList<String> names = new ArrayList<>();
        names.add("Dariia");
        names.add("Ayana");
        names.add("Isayama");
        for(int i = 0; i < names.size(); i++) {
            if(names.get(i).length() % 2 == 0) {
                names.remove(names.get(i));
            }
        } System.out.println(names);

        //13. find smallest element

    }
}